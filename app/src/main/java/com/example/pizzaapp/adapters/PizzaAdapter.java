package com.example.pizzaapp.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.pizzaapp.R;
import com.example.pizzaapp.activities.PizzaDetailActivity;
import com.example.pizzaapp.models.Pizza;
import com.squareup.picasso.Picasso;
import java.util.List;


public class PizzaAdapter extends RecyclerView.Adapter<PizzaAdapter.PizzaViewHolder> {
    private Context context;
    private List<Pizza> pizzaList;

    public PizzaAdapter(Context context, List<Pizza> pizzaList) {
        this.context = context;
        this.pizzaList = pizzaList;
    }

    @Override
    public PizzaViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(this.context).inflate(R.layout.item_pizza, parent, false);
        return new PizzaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(PizzaViewHolder holder, int position) {
        final Pizza pizza = this.pizzaList.get(position);
        holder.tvPizzaName.setText(pizza.getName());
        holder.tvPizzaPrice.setText(String.format("Rs. %.2f", Double.valueOf(pizza.getPrice())));
        if (pizza.getImageUrl() != null && !pizza.getImageUrl().isEmpty()) {
            Picasso.get().load(pizza.getImageUrl()).placeholder(R.drawable.ic_launcher_background).into(holder.ivPizza);
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                this.f$0.m189xb918cdd9(pizza, view);
            }
        });
    }


void m189xb918cdd9(Pizza pizza, View v) {
        Intent intent = new Intent(this.context, (Class<?>) PizzaDetailActivity.class);
        intent.putExtra("pizza_id", pizza.getId());
        this.context.startActivity(intent);
    }

    @Override
    public int getItemCount() {
        return this.pizzaList.size();
    }

    public static class PizzaViewHolder extends RecyclerView.ViewHolder {
        TextView btnAdd;
        ImageView ivPizza;
        TextView tvPizzaName;
        TextView tvPizzaPrice;

        public PizzaViewHolder(View itemView) {
            super(itemView);
            this.ivPizza = (ImageView) itemView.findViewById(R.id.ivPizza);
            this.tvPizzaName = (TextView) itemView.findViewById(R.id.tvPizzaName);
            this.tvPizzaPrice = (TextView) itemView.findViewById(R.id.tvPizzaPrice);
            this.btnAdd = (TextView) itemView.findViewById(R.id.btnAdd);
        }
    }
}