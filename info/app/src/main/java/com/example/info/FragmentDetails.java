package com.example.info;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FragmentDetails extends Fragment {

    private ImageView carLogo;
    private TextView carInfo;
    private Car currentCar;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_details, container, false);
        carLogo = view.findViewById(R.id.carLogo);
        carInfo = view.findViewById(R.id.carInfo);
        return view;
    }

    public void updateCar(Car car) {
        currentCar = car;
        carLogo.setImageResource(car.getLogoRes());
        carInfo.setText(car.getModel());
    }

    @SuppressLint("SetTextI18n")
    public void showCarInfo() {
        if (currentCar != null) carInfo.setText("Model: " + currentCar.getModel());
    }

    @SuppressLint("SetTextI18n")
    public void showOwnerInfo() {
        if (currentCar != null) carInfo.setText("Owner: " + currentCar.getOwner());
    }
}
