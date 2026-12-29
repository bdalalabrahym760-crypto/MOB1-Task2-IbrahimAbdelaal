package com.example.courses;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {
    private final int[] images = {R.drawable.architecture, R.drawable.crafts, R.drawable.business,
            R.drawable.culinary, R.drawable.design, R.drawable.fashion, R.drawable.film,
            R.drawable.gaming, R.drawable.drawing, R.drawable.lifestyle};
    private final String[] names = {"Architecture", "Crafts", "Business", "Culinary", "Design",
            "Fashion", "Film", "Gaming", "Drawing", "Lifestyle"};
    private final int[] counts = {58, 121, 78, 118, 423, 92, 165, 164, 326, 305};

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        RecyclerView list = findViewById(R.id.list);
        list.setLayoutManager(new GridLayoutManager(this, 2));
        list.setAdapter(new RecyclerView.Adapter<Holder>() {
            @NonNull
            public Holder onCreateViewHolder(@NonNull ViewGroup parent, int type) {
                return new Holder(LayoutInflater.from(parent.getContext())
                        .inflate(R.layout.item, parent, false));
            }
            public void onBindViewHolder(@NonNull Holder h, int i) {
                ((ImageView) h.itemView.findViewById(R.id.image)).setImageResource(images[i]);
                ((TextView) h.itemView.findViewById(R.id.text)).setText(names[i]);
                ((TextView) h.itemView.findViewById(R.id.count)).setText(String.valueOf(counts[i]));
            }
            public int getItemCount() { return images.length; }
        });
    }

    static class Holder extends RecyclerView.ViewHolder {
        Holder(View view) { super(view); }
    }
}