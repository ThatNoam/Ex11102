package com.example.ex11102;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{

    Button btnNext;
    EditText etStep, etStart;
    RadioGroup rgBase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnNext = findViewById(R.id.btnNext);
        etStep = findViewById(R.id.etStep);
        etStart = findViewById(R.id.etStart);
        rgBase = findViewById(R.id.rgBase);

        btnNext.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v == btnNext){
            String startText = etStart.getText().toString().trim();
            String stepText = etStep.getText().toString().trim();
            if (startText.isEmpty() || stepText.isEmpty()) {
                Toast.makeText(this, "fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            int start, step;
            try {
                start = Integer.parseInt(startText);
                step = Integer.parseInt(stepText);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "enter numbers only", Toast.LENGTH_SHORT).show();
                return;
            }

            if (step == 0) {
                Toast.makeText(this, "Step cannot be 0", Toast.LENGTH_SHORT).show();
                return;
            }

            int checkedId = rgBase.getCheckedRadioButtonId();
            if (checkedId == -1) {
                Toast.makeText(this, "select a base", Toast.LENGTH_SHORT).show();
                return;
            }
            String base;
            if (checkedId == R.id.rbBin) {
                base = "BIN";
            } else if (checkedId == R.id.rbHex) {
                base = "HEX";
            } else {
                base = "DEC";
            }

            Intent intent = new Intent(this, ListActivity.class);
            intent.putExtra("start", start);
            intent.putExtra("step", step);
            intent.putExtra("base", base);
            startActivity(intent);
        }
    }
}