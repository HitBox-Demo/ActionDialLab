package com.example.actiondiallab;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnDial, btnPolice, btnAmbulance, btnFire;
    EditText etPhone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPhone = findViewById(R.id.etPhone);
        btnDial = findViewById(R.id.btnDial);
        btnPolice = findViewById(R.id.btnPolice);
        btnAmbulance = findViewById(R.id.btnAmbulance);
        btnFire = findViewById(R.id.btnFire);

        btnDial.setOnClickListener(v -> {
            String number = etPhone.getText().toString().trim();

            if (number.isEmpty()) {
                number = "999";
            } else if (number.startsWith("0")) {
                number = "+60" + number.substring(1);
            }

            dialNumber(number);
        });

        btnPolice.setOnClickListener(v -> dialNumber("999"));
        btnAmbulance.setOnClickListener(v -> dialNumber("999"));
        btnFire.setOnClickListener(v -> dialNumber("999"));
    }

    private void dialNumber(String number) {
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + number));
        startActivity(intent);
    }
}
