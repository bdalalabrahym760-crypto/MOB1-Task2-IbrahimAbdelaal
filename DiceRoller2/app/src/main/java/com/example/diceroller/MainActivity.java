package com.example.diceroller;

import android.os.Bundle;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private final int[] images = {R.drawable.dice_1, R.drawable.dice_2, R.drawable.dice_3,
            R.drawable.dice_4, R.drawable.dice_5, R.drawable.dice_6};
    private int index = 0;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        ImageView dice = findViewById(R.id.dice);
        if (state != null) index = state.getInt("index");
        dice.setImageResource(images[index]);
        findViewById(R.id.roll).setOnClickListener(v -> {
            index = new Random().nextInt(6);
            dice.setImageResource(images[index]);
        });
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle out) {
        super.onSaveInstanceState(out);
        out.putInt("index", index);
    }
}