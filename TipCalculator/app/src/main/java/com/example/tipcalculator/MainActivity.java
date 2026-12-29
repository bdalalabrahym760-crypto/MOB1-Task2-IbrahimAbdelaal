package com.example.tipcalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.materialswitch.MaterialSwitch;
import java.text.NumberFormat;

public class MainActivity extends AppCompatActivity {
    private EditText amount, percent;
    private MaterialSwitch round;
    private TextView result;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        amount = findViewById(R.id.amount);
        percent = findViewById(R.id.percent);
        round = findViewById(R.id.round);
        result = findViewById(R.id.result);
        TextWatcher watcher = new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            public void onTextChanged(CharSequence s, int a, int b, int c) {}
            public void afterTextChanged(Editable s) { calculate(); }
        };
        amount.addTextChangedListener(watcher);
        percent.addTextChangedListener(watcher);
        round.setOnCheckedChangeListener((button, checked) -> calculate());
        calculate();
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle state) {
        super.onRestoreInstanceState(state);
        calculate();
    }

    private double parse(EditText field) {
        try {
            return Double.parseDouble(field.getText().toString());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private void calculate() {
        double tip = parse(amount) * parse(percent) / 100;
        if (round.isChecked()) tip = Math.ceil(tip);
        result.setText("Tip Amount: " + NumberFormat.getCurrencyInstance().format(tip));
    }
}