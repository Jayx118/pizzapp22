package com.example.pizzaapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pizzaapp.R;
import com.example.pizzaapp.adapters.CartAdapter;
import com.example.pizzaapp.models.CartItem;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class CartActivity extends AppCompatActivity {

    private Button btnCheckout;
    private RecyclerView cartRecyclerView;
    private TextView tvEmpty, tvTotal;

    private List<CartItem> cartItems;
    private CartAdapter cartAdapter;

    private DatabaseReference cartRef;
    private FirebaseUser currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        cartRecyclerView = findViewById(R.id.cartRecyclerView);
        tvTotal = findViewById(R.id.tvTotal);
        tvEmpty = findViewById(R.id.tvEmpty);
        btnCheckout = findViewById(R.id.btnCheckout);

        cartItems = new ArrayList<>();
        cartAdapter = new CartAdapter(cartItems, this::removeItemFromCart);

        cartRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        cartRecyclerView.setAdapter(cartAdapter);

        currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser == null) {
            tvEmpty.setText("Please login to view your cart");
            tvEmpty.setVisibility(TextView.VISIBLE);
            cartRecyclerView.setVisibility(RecyclerView.GONE);
            btnCheckout.setEnabled(false);
            return;
        }

        cartRef = FirebaseDatabase.getInstance().getReference("carts").child(currentUser.getUid());
        loadCartItems();

        btnCheckout.setOnClickListener(v -> {
            if (cartItems.isEmpty()) {
                Toast.makeText(this, "Your cart is empty", Toast.LENGTH_SHORT).show();
            } else {
                startActivity(new Intent(this, CheckoutActivity.class));
            }
        });
    }

    private void loadCartItems() {
        cartRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                cartItems.clear();
                double total = 0.0;

                for (DataSnapshot itemSnapshot : snapshot.getChildren()) {
                    CartItem item = itemSnapshot.getValue(CartItem.class);
                    if (item != null) {
                        item.setId(itemSnapshot.getKey());
                        cartItems.add(item);
                        total += item.getPrice() * item.getQuantity();
                    }
                }

                cartAdapter.notifyDataSetChanged();
                tvTotal.setText(String.format("Total: Rs. %.2f", total));

                if (cartItems.isEmpty()) {
                    tvEmpty.setVisibility(TextView.VISIBLE);
                    tvEmpty.setText("Your cart is empty");
                    cartRecyclerView.setVisibility(RecyclerView.GONE);
                    btnCheckout.setEnabled(false);
                } else {
                    tvEmpty.setVisibility(TextView.GONE);
                    cartRecyclerView.setVisibility(RecyclerView.VISIBLE);
                    btnCheckout.setEnabled(true);
                }
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(CartActivity.this, "Failed to load cart: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void removeItemFromCart(String itemId) {
        if (cartRef != null) {
            cartRef.child(itemId).removeValue()
                    .addOnSuccessListener(aVoid -> Toast.makeText(this, "Item removed", Toast.LENGTH_SHORT).show())
                    .addOnFailureListener(e -> Toast.makeText(this, "Failed to remove item: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        }
    }
}
