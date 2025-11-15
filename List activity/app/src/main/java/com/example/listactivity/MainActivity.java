package com.example.listactivity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    FruitAdapter adapter;
    List<Fruit> fruitList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        fruitList = new ArrayList<>();
        fruitList = new ArrayList<>();
        fruitList.add(new Fruit("Apple", R.drawable.apple, "Apple is a sweet red fruit rich in vitamins."));
        fruitList.add(new Fruit("Cherry", R.drawable.cherry, "Cherry is small and red with a sweet taste."));
        fruitList.add(new Fruit("Grapes", R.drawable.grapes, "Grapes can be green or black, very juicy."));
        fruitList.add(new Fruit("Pear", R.drawable.pear, "Pear is green and very refreshing fruit."));
        fruitList.add(new Fruit("Kiwi", R.drawable.kiwi, "Kiwi is brown outside and green inside."));
        fruitList.add(new Fruit("Lychee", R.drawable.lychee, "Lychee is sweet with white pulp."));
        fruitList.add(new Fruit("Mango", R.drawable.mango, "Mango is called the king of fruits."));
        fruitList.add(new Fruit("Orange", R.drawable.orange, "Orange is rich in Vitamin C."));
        fruitList.add(new Fruit("Papaya", R.drawable.papaya, "Papaya is orange fruit with lots of nutrients."));
        fruitList.add(new Fruit("Pineapple", R.drawable.pineapple, "Pineapple is tropical fruit with sweet and sour taste."));
        fruitList.add(new Fruit("Strawberry", R.drawable.strawberry, "Strawberries are red and very tasty."));
        fruitList.add(new Fruit("Blackberry", R.drawable.blackberry, "Blackberry is small, black and juicy fruit."));
        fruitList.add(new Fruit("Dragon Fruit", R.drawable.dragen, "Dragon fruit is pink outside and white with black seeds inside."));
        fruitList.add(new Fruit("Peach", R.drawable.peach, "Peach is soft and sweet fruit with a fuzzy skin."));
        fruitList.add(new Fruit("Pomegranate", R.drawable.pomogrenet, "Pomegranate is red and full of juicy seeds."));
        fruitList.add(new Fruit("Watermelon", R.drawable.watermelon, "Watermelon is large and juicy with red flesh."));

        adapter = new FruitAdapter(this, fruitList);
        recyclerView.setAdapter(adapter);
    }
}
