package com.example.heritagemaps;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class RegisterPage extends AppCompatActivity {

    com.google.android.material.textfield.TextInputEditText
            name, dob, aadhar_number, city, state, pincode, phone_number;
    Button submit;
    TextView tvGoLogin;
    DBHelper MyDB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_page);

        name         = findViewById(R.id.name);
        dob          = findViewById(R.id.dob);
        aadhar_number = findViewById(R.id.aadhar);
        city         = findViewById(R.id.city);
        state        = findViewById(R.id.state);
        pincode      = findViewById(R.id.pincode);
        phone_number = findViewById(R.id.phonenumber);
        submit       = findViewById(R.id.submit);
        tvGoLogin    = findViewById(R.id.tv_go_login);
        MyDB         = new DBHelper(this);

        // Auto-format DOB as MM-DD-YYYY
        dob.setFilters(new InputFilter[]{ new InputFilter.LengthFilter(10) });
        dob.addTextChangedListener(new TextWatcher() {
            private boolean isFormatting;

            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (isFormatting) return;
                isFormatting = true;

                String digits = s.toString().replaceAll("[^\\d]", "");
                StringBuilder formatted = new StringBuilder();

                for (int i = 0; i < digits.length() && i < 8; i++) {
                    if (i == 2 || i == 4) formatted.append("-");
                    formatted.append(digits.charAt(i));
                }

                dob.setText(formatted.toString());
                dob.setSelection(formatted.length());
                isFormatting = false;
            }
        });

        submit.setOnClickListener(v -> {
            String namee        = name.getText().toString().trim();
            String dobb         = dob.getText().toString().trim();
            String aadhar_numberr = aadhar_number.getText().toString().trim();
            String cityy        = city.getText().toString().trim();
            String statee       = state.getText().toString().trim();
            String pincodee     = pincode.getText().toString().trim();
            String phone_numberr = phone_number.getText().toString().trim();

            if (namee.isEmpty() || dobb.isEmpty() || aadhar_numberr.isEmpty() ||
                    cityy.isEmpty() || statee.isEmpty() || pincodee.isEmpty() || phone_numberr.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (MyDB.checkaadhar(aadhar_numberr)) {
                Toast.makeText(this, "Account already exists. Please sign in.",
                        Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, LoginPage.class));
                return;
            }

            boolean res = MyDB.insertData(namee, dobb, aadhar_numberr,
                    cityy, statee, pincodee, phone_numberr);

            if (res) {
                Toast.makeText(this, "Registration successful!", Toast.LENGTH_SHORT).show();
                // Go back to Auth Landing after registration
                Intent intent = new Intent(this, AuthLandingActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Registration failed. Try again.", Toast.LENGTH_SHORT).show();
            }
        });

        tvGoLogin.setOnClickListener(v ->
                startActivity(new Intent(this, LoginPage.class)));
    }
}
