package com.example.pizzaapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.pizzaapp.R;
import com.example.pizzaapp.adapters.PizzaAdapter;
import com.example.pizzaapp.models.Pizza;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView pizzaRecyclerView;
    private PizzaAdapter pizzaAdapter;
    private List<Pizza> pizzaList;
    private ImageView ivCart;
    private TextView tvCartCount;

    private DatabaseReference pizzaRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        pizzaRecyclerView = findViewById(R.id.pizzaRecyclerView);
        ivCart = findViewById(R.id.ivCart);
        tvCartCount = findViewById(R.id.tvCartCount);


        pizzaList = new ArrayList<>();
        pizzaAdapter = new PizzaAdapter(this, pizzaList);
        pizzaRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        pizzaRecyclerView.setAdapter(pizzaAdapter);


        pizzaRef = FirebaseDatabase.getInstance().getReference("pizzas");
        loadPizzas();


        ivCart.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, com.example.pizzaapp.activities.CartActivity.class));
        });
    }

    private void loadPizzas() {
        pizzaRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                pizzaList.clear();
                for (DataSnapshot pizzaSnapshot : snapshot.getChildren()) {
                    Pizza pizza = pizzaSnapshot.getValue(Pizza.class);
                    if (pizza != null) {
                        pizzaList.add(pizza);
                    }
                }
                pizzaAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(DatabaseError error) {

            }
        });
    }


    private void updateCartCount(int count) {
        if (count > 0) {
            tvCartCount.setVisibility(View.VISIBLE);
            tvCartCount.setText(String.valueOf(count));
        } else {
            tvCartCount.setVisibility(View.GONE);
        }
    }
}
