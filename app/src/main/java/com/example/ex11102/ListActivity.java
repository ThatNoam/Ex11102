package com.example.ex11102;

import android.os.Bundle;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ListActivity extends AppCompatActivity implements View.OnClickListener, AdapterView.OnItemSelectedListener {

    Button btnBack;
    Spinner spNumbers;
    TextView tvInfo;

    long start, step;
    String base;
    long[] series = new long[20];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);

        btnBack = findViewById(R.id.btnBack);
        spNumbers = findViewById(R.id.spNumbers);
        tvInfo = findViewById(R.id.tvInfo);

        start = getIntent().getIntExtra("start", 0);
        step = getIntent().getIntExtra("step", 1);
        base = getIntent().getStringExtra("base");
        if (base == null) {
            base = "DEC";
        }

        for (int k = 0; k < 20; k++) {
            series[k] = start + k * step;
        }

        String[] items = new String[20];
        for (int k = 0; k < 20; k++) {
            items[k] = toBase(series[k], base);
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, items);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spNumbers.setAdapter(adapter);

        spNumbers.setOnItemSelectedListener(this);
        btnBack.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v == btnBack) {
            finish();
        }
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        tvInfo.setText(buildIdCard(series[position]));
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
        tvInfo.setText("select a number");
    }

    String toBase(long n, String base) {
        String sign = "";
        if (n < 0) {
            sign = "-";
        }
        long abs = Math.abs(n);

        if (base.equals("BIN")) {
            return sign + Long.toBinaryString(abs);
        } else if (base.equals("HEX")) {
            return sign + Long.toHexString(abs).toUpperCase();
        } else {
            return Long.toString(n);
        }
    }

    String buildIdCard(long n) {
        long abs = Math.abs(n);

        String parity;
        if (abs % 2 == 0) {
            parity = "even";
        } else {
            parity = "odd";
        }

        int onBits = Long.bitCount(abs);

        String card = "DEC: " + Long.toString(n) + "\n";
        card += "BIN: " + toBase(n, "BIN") + "\n";
        card += "HEX: " + toBase(n, "HEX") + "\n\n";
        card += parity + "\n";
        card += "bits on (1): " + onBits;
        return card;
    }
}