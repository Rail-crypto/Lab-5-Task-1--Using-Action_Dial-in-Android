package com.example.actiondiallab;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etPhone;
    Button btnDial, btnPolice, btnAmbulance, btnFire;

    private void dialNumber(String number) {
        Intent dialIntent = new Intent(Intent.ACTION_DIAL);
        dialIntent.setData(Uri.parse("tel:" + number));
        startActivity(dialIntent);
    }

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
            String phoneNumber = etPhone.getText().toString().trim();

            if (phoneNumber.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please enter a phone number", Toast.LENGTH_SHORT).show();
                return;
            }

            if (phoneNumber.startsWith("0") && phoneNumber.length() > 2) {
                phoneNumber = "+60" + phoneNumber.substring(1);
            }

            dialNumber(phoneNumber);
        });


        btnPolice.setOnClickListener(v -> dialNumber("999"));

        btnAmbulance.setOnClickListener(v -> dialNumber("911"));

        btnFire.setOnClickListener(v -> dialNumber("994"));
    }
}