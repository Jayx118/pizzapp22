package com.example.pizzaapp.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.pizzaapp.R;
import com.example.pizzaapp.models.Pizza;
import com.squareup.picasso.Picasso;



public class PizzaDetailActivity extends AppCompatActivity {
    private Button btnAddToCart;
    private Button btnDecrease;
    private Button btnIncrease;
    private ImageView ivPizza;
    private Pizza pizza;
    private int quantity = 1;
    private RadioGroup rgCrust;
    private RadioGroup rgSize;
    private TextView tvPizzaDescription;
    private TextView tvPizzaName;
    private TextView tvPizzaPrice;
    private TextView tvQuantity;

    static int access$008(PizzaDetailActivity x0) {
        int i = x0.quantity;
        x0.quantity = i + 1;
        return i;
    }

    static int access$010(PizzaDetailActivity x0) {
        int i = x0.quantity;
        x0.quantity = i - 1;
        return i;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pizza_detail);
        this.ivPizza = (ImageView) findViewById(R.id.ivPizza);
        this.tvPizzaName = (TextView) findViewById(R.id.tvPizzaName);
        this.tvPizzaDescription = (TextView) findViewById(R.id.tvPizzaDescription);
        this.tvPizzaPrice = (TextView) findViewById(R.id.tvPizzaPrice);
        this.tvQuantity = (TextView) findViewById(R.id.tvQuantity);
        this.rgSize = (RadioGroup) findViewById(R.id.rgSize);
        this.rgCrust = (RadioGroup) findViewById(R.id.rgCrust);
        this.btnDecrease = (Button) findViewById(R.id.btnDecrease);
        this.btnIncrease = (Button) findViewById(R.id.btnIncrease);
        this.btnAddToCart = (Button) findViewById(R.id.btnAddToCart);
        String pizzaId = getIntent().getStringExtra("pizza_id");
        loadPizzaDetails(pizzaId);
        this.btnDecrease.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (PizzaDetailActivity.this.quantity > 1) {
                    PizzaDetailActivity.access$010(PizzaDetailActivity.this);
                    PizzaDetailActivity.this.tvQuantity.setText(String.valueOf(PizzaDetailActivity.this.quantity));
                }
            }
        });
        this.btnIncrease.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PizzaDetailActivity.access$008(PizzaDetailActivity.this);
                PizzaDetailActivity.this.tvQuantity.setText(String.valueOf(PizzaDetailActivity.this.quantity));
            }
        });
        this.btnAddToCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PizzaDetailActivity.this.addToCart();
            }
        });
    }

    private void loadPizzaDetails(String pizzaId) {
        this.pizza = new Pizza(pizzaId, "Margherita Pizza", "Classic cheese pizza with tomato sauce and mozzarella", 12.99d, "Vegetarian", null, null, "https://example.com/pizza_margherita.jpg");
        this.tvPizzaName.setText(this.pizza.getName());
        this.tvPizzaDescription.setText(this.pizza.getDescription());
        this.tvPizzaPrice.setText(String.format("Rs. %.2f", Double.valueOf(this.pizza.getPrice())));
        Picasso.get().load(this.pizza.getImageUrl()).placeholder(R.drawable.ic_launcher_background).into(this.ivPizza);
    }


    public void addToCart() {
        this.rgSize.getCheckedRadioButtonId();
        this.rgCrust.getCheckedRadioButtonId();
        Toast.makeText(this, "Added to cart: " + this.pizza.getName(), 0).show();
        finish();
    }
}