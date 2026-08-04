package com.example.heritagemaps;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class AuthLandingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth_landing);

        Button btnRegister = findViewById(R.id.btn_register);
        Button btnLogin    = findViewById(R.id.btn_login);

        btnRegister.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterPage.class)));

        btnLogin.setOnClickListener(v ->
                startActivity(new Intent(this, LoginPage.class)));
    }
}
