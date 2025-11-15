package com.example.listactivity;


import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class FruitAdapter extends RecyclerView.Adapter<FruitAdapter.FruitViewHolder> {
    private Context context;
    private List<Fruit> fruitList;

    public FruitAdapter(Context context, List<Fruit> fruitList) {
        this.context = context;
        this.fruitList = fruitList;
    }

    @NonNull
    @Override
    public FruitViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_fruit, parent, false);
        return new FruitViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FruitViewHolder holder, int position) {
        Fruit fruit = fruitList.get(position);
        holder.name.setText(fruit.getName());
        holder.image.setImageResource(fruit.getImageRes());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, FruitDetailActivity.class);
            intent.putExtra("fruitName", fruit.getName());
            intent.putExtra("fruitImage", fruit.getImageRes());
            intent.putExtra("fruitDesc", fruit.getDescription());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return fruitList.size();
    }

    public static class FruitViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView name;

        public FruitViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.fruitImage);
            name = itemView.findViewById(R.id.fruitName);
        }
    }
}

