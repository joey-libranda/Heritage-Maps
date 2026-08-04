package com.example.heritagemaps;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class LoginPage extends AppCompatActivity {

    Button btnSubmit;
    TextView tvGoRegister;
    com.google.android.material.textfield.TextInputEditText aadhar_number;
    DBHelper MyDB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_page);

        aadhar_number = findViewById(R.id.aadhar);
        btnSubmit     = findViewById(R.id.submit);
        tvGoRegister  = findViewById(R.id.tv_go_register);
        MyDB          = new DBHelper(this);

        btnSubmit.setOnClickListener(v -> {
            String input = aadhar_number.getText().toString().trim();
            if (input.isEmpty()) {
                Toast.makeText(this, "Please enter your passcode / phone number",
                        Toast.LENGTH_SHORT).show();
                return;
            }
            if (!MyDB.checkaadhar(input)) {
                Toast.makeText(this, "User not found. Please register first.",
                        Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, RegisterPage.class));
            } else {
                // ✅ Go to Heritage Maps landing page
                Intent intent = new Intent(this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
            }
        });

        tvGoRegister.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterPage.class)));
    }
}