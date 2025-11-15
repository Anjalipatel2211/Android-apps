package com.example.listactivity;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class FruitDetailActivity extends AppCompatActivity {

    ImageView fruitImage;
    TextView fruitName, fruitDesc ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fruit_detail);

        fruitImage = findViewById(R.id.detailImage);
        fruitName = findViewById(R.id.detailName);
        fruitDesc = findViewById(R.id.detailDesc);

        String name = getIntent().getStringExtra("fruitName");
        int image = getIntent().getIntExtra("fruitImage", 0);
        String desc = getIntent().getStringExtra( "fruitDesc");

        fruitName.setText(name);
        fruitImage.setImageResource(image);
        fruitDesc.setText(desc);
    }

}

