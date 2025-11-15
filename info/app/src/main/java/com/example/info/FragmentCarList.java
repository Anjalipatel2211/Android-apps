package com.example.info;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class FragmentCarList extends Fragment {

    OnCarSelectedListener listener;

    public interface OnCarSelectedListener {
        void onCarSelected(Car car);
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnCarSelectedListener) {
            listener = (OnCarSelectedListener) context;
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_car_list, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        List<Car> cars = new ArrayList<>();
        // ✅ Correct constructor order: brand, model, owner, logoRes

        cars.add(new Car("Mercedes", "E200", "Rahul", R.drawable.mercedes));
        cars.add(new Car("Nissan", "Almera", "Karan", R.drawable.nissan));
        cars.add(new Car("Mercedes", "E160", "priya", R.drawable.mercedes));
        cars.add(new Car("Rolls Royce", "Rolls-Royce La Rose Noire Droptail", "avisha", R.drawable.royce));
        cars.add(new Car("Porsche", "911", "Anjali", R.drawable.porsche));

        CarAdapter adapter = new CarAdapter(cars, listener);
        recyclerView.setAdapter(adapter);

        return view;
    }
}
