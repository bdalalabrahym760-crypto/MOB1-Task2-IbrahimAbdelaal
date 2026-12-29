package com.example.affirmations;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {
    private final int[] images = {R.drawable.image1, R.drawable.image2, R.drawable.image3,
            R.drawable.image4, R.drawable.image5, R.drawable.image6, R.drawable.image7,
            R.drawable.image8, R.drawable.image9, R.drawable.image10};
    private final String[] texts = {"I am strong.", "I believe in myself.",
            "Every day is a new chance.", "I am growing every day.", "I can do hard things.",
            "My effort matters.", "I learn from my mistakes.", "I am grateful for today.",
            "I choose to be positive.", "I am proud of my progress."};

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        RecyclerView list = findViewById(R.id.list);
        list.setLayoutManager(new LinearLayoutManager(this));
        list.setAdapter(new RecyclerView.Adapter<Holder>() {
            @NonNull
            public Holder onCreateViewHolder(@NonNull ViewGroup parent, int type) {
                return new Holder(LayoutInflater.from(parent.getContext())
                        .inflate(R.layout.item, parent, false));
            }
            public void onBindViewHolder(@NonNull Holder h, int i) {
                ((ImageView) h.itemView.findViewById(R.id.image)).setImageResource(images[i]);
                ((TextView) h.itemView.findViewById(R.id.text)).setText(texts[i]);
            }
            public int getItemCount() { return images.length; }
        });
    }

    static class Holder extends RecyclerView.ViewHolder {
        Holder(View view) { super(view); }
    }
}