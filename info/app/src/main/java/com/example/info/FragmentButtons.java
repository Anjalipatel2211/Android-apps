package com.example.info;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FragmentButtons extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_buttons, container, false);

        Button btnCarInfo = view.findViewById(R.id.btnCarInfo);
        Button btnOwnerInfo = view.findViewById(R.id.btnOwnerInfo);

        btnCarInfo.setOnClickListener(v -> {
            FragmentDetails fragment = (FragmentDetails) getParentFragmentManager()
                    .findFragmentById(R.id.fragment_container3);
            if (fragment != null) fragment.showCarInfo();
        });

        btnOwnerInfo.setOnClickListener(v -> {
           FragmentDetails fragment = (FragmentDetails) getParentFragmentManager()
                    .findFragmentById(R.id.fragment_container3);
            if (fragment != null) fragment.showOwnerInfo();
        });

        return view;
    }
}
