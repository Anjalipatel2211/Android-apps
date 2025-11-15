package com.example.info;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements FragmentCarList.OnCarSelectedListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container1, new FragmentCarList())
                    .replace(R.id.fragment_container2, new FragmentButtons())
                    .replace(R.id.fragment_container3, new FragmentDetails())
                    .commit();
        }
    }

    @Override
    public void onCarSelected(Car car) {
        FragmentDetails fragment = (FragmentDetails) getSupportFragmentManager()
                .findFragmentById(R.id.fragment_container3);

        if (fragment != null) {
            fragment.updateCar(car);
        }
    }
}
