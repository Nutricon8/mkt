package com.codespear.mkt;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class LoginActivity extends AppCompatActivity {

    EditText textEmail, textPassword;
    TextView btnSignup;
    Button btnLogin;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        btnLogin = findViewById(R.id.btnLogin);
        textEmail = findViewById(R.id.textEmail);
        textPassword = findViewById(R.id.textPassword);
        btnSignup = findViewById(R.id.btnSignup);

        btnLogin.setOnClickListener(v -> handleLogin());


        btnSignup.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            finish();
            startActivity(intent);
        });
    }


    private void handleLogin () {
        if (!validateEmail() | !validatePassword()) {
            return;
        }
        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        startActivity(intent);
    }

    private boolean validateEmail() {
        String val = textEmail.getText().toString().trim();
        String checkEmail = "[a-zA-Z0-9._-]+@[a-z]+.+[a-z]+";
        if (val.isEmpty()) {
            textEmail.setError("Field can not be empty");
            return false;
        } else if (!val.matches(checkEmail)) {
            textEmail.setError("Invalid Email!");
            return false;
        }else {
            textEmail.setError(null);
            return true;
        }
    }

    private boolean validatePassword() {
        String val = textPassword.getText().toString().trim();
        if (val.isEmpty()) {
            textPassword.setError("Field can not be empty");
            return false;
        }else {
            textPassword.setError(null);
            return true;
        }
    }
}