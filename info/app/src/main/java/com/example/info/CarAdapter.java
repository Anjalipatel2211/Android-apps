package com.example.info;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CarAdapter extends RecyclerView.Adapter<CarAdapter.CarViewHolder> {

    private final List<Car> carList;
    private final FragmentCarList.OnCarSelectedListener listener;

    public CarAdapter(List<Car> carList, FragmentCarList.OnCarSelectedListener listener) {
        this.carList = carList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_car, parent, false);
        return new CarViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CarViewHolder holder, int position) {
        Car car = carList.get(position);

        holder.logo.setImageResource(car.getLogoRes());
        holder.brand.setText(car.getBrand());   // Brand name
        holder.model.setText(car.getModel());   // Model name
        holder.name.setText(car.getOwner());    // Owner name

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCarSelected(car);
            }
        });
    }

    @Override
    public int getItemCount() {
        return carList != null ? carList.size() : 0;
    }

    static class CarViewHolder extends RecyclerView.ViewHolder {
        ImageView logo;
        TextView brand, model, name;

        CarViewHolder(@NonNull View itemView) {
            super(itemView);
            logo = itemView.findViewById(R.id.logo);
            brand = itemView.findViewById(R.id.tvCarBrand);
            model = itemView.findViewById(R.id.model);
            name = itemView.findViewById(R.id.tvCarName);
        }
    }
}
