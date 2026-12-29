package com.example.lemonade;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private final int[] images = {R.drawable.lemon_tree, R.drawable.lemon_squeeze,
            R.drawable.lemon_drink, R.drawable.lemon_restart};
    private final String[] labels = {"Tap the lemon tree to select a lemon",
            "Keep tapping the lemon to squeeze it", "Tap the lemonade to drink it",
            "Tap the empty glass to start again"};
    private int step = 0, squeezes = 0;
    private ImageButton image;
    private TextView label;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        image = findViewById(R.id.image);
        label = findViewById(R.id.label);
        if (state != null) {
            step = state.getInt("step");
            squeezes = state.getInt("squeezes");
        }
        show();
        image.setOnClickListener(v -> {
            if (step == 0) squeezes = 2 + new Random().nextInt(3);
            if (step == 1 && --squeezes > 0) return;
            step = (step + 1) % 4;
            show();
        });
    }

    private void show() {
        image.setImageResource(images[step]);
        image.setContentDescription(labels[step]);
        label.setText(labels[step]);
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle out) {
        super.onSaveInstanceState(out);
        out.putInt("step", step);
        out.putInt("squeezes", squeezes);
    }
}