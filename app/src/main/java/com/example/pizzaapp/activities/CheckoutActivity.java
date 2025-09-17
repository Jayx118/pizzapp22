package com.example.pizzaapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pizzaapp.R;
import com.example.pizzaapp.models.CartItem;
import com.example.pizzaapp.models.Order;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.Date;
import java.util.List;

public class CheckoutActivity extends AppCompatActivity {

    private Button btnPlaceOrder;
    private List<CartItem> cartItems;
    private FirebaseFirestore db;
    private FirebaseAuth mAuth;
    private RadioGroup rgPayment;
    private double total;
    private TextView tvDeliveryAddress;
    private TextView tvTotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        tvTotal = findViewById(R.id.tvTotal);
        tvDeliveryAddress = findViewById(R.id.tvDeliveryAddress);
        rgPayment = findViewById(R.id.rgPayment);
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder);

        total = 1299.0; // You should calculate from cartItems
        tvTotal.setText(String.format("Rs. %.2f", total));
        tvDeliveryAddress.setText("123 Main Street, Colombo");

        btnPlaceOrder.setOnClickListener(v -> {
            int selectedId = rgPayment.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(this, "Please select a payment method", Toast.LENGTH_SHORT).show();
                return;
            }
            RadioButton radioButton = findViewById(selectedId);
            String paymentMethod = radioButton.getText().toString();
            createOrder(paymentMethod);
        });
    }

    private void createOrder(final String paymentMethod) {
        final String userId = mAuth.getCurrentUser().getUid();
        final String orderId = db.collection("orders").document().getId();

        db.collection("users").document(userId).get()
                .addOnSuccessListener(documentSnapshot -> {
                    String userName = documentSnapshot.getString("name");
                    String userAddress = documentSnapshot.getString("address");
                    String userPhone = documentSnapshot.getString("phone");

                    Order order = new Order(orderId, userId, userName, userAddress, userPhone,
                            cartItems, total, "Preparing", new Date(), null,
                            "branch1", "Colombo Branch", "123 Galle Road, Colombo", paymentMethod);

                    db.collection("orders").document(orderId).set(order)
                            .addOnSuccessListener(aVoid -> {
                                clearCart();
                                Intent intent = new Intent(CheckoutActivity.this, OrderTrackingActivity.class);
                                intent.putExtra("order_id", orderId);
                                startActivity(intent);
                                finish();
                            })
                            .addOnFailureListener(e ->
                                    Toast.makeText(CheckoutActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                            );
                })
                .addOnFailureListener(e ->
                        Toast.makeText(CheckoutActivity.this, "Error fetching user info: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                );
    }

    private void clearCart() {
        String userId = mAuth.getCurrentUser().getUid();
        db.collection("users").document(userId).collection("cart").get()
                .addOnSuccessListener(querySnapshot -> {
                    for (QueryDocumentSnapshot document : querySnapshot) {
                        document.getReference().delete();
                    }
                });
    }
}
