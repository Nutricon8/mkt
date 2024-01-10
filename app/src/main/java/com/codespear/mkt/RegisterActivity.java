package com.codespear.mkt;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class RegisterActivity extends AppCompatActivity {
    EditText textUsername, textEmail, textPassword, textRepeatPassword;
    TextView btnSignin;
    CheckBox checkBox;
    Button btnRegister;

    private FirebaseAuth mAuth;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        btnRegister = findViewById(R.id.btnRegister);
        textUsername = findViewById(R.id.textUsername);
        textEmail = findViewById(R.id.textEmail);
        textPassword = findViewById(R.id.textPassword);
        textRepeatPassword = findViewById(R.id.textRepeatPassword);
        checkBox = findViewById(R.id.checkBox);
        btnSignin = findViewById(R.id.btnSignin);

        mAuth = FirebaseAuth.getInstance();

        btnRegister.setOnClickListener(V -> handleRegister());

        btnSignin.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            finish();
            startActivity(intent);
        });

        FirebaseUser currentUser = mAuth.getCurrentUser();

        if(currentUser != null) {
            finish();
            startActivity(new Intent(RegisterActivity.this, MainActivity.class));
        }
    }

    private void handleRegister () {
        if (! validateUsername() | !validateEmail() | !validatePassword() | !validateRepeatPassword() | !validateCheckBox()) {
            return;
        }
        Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
        startActivity(intent);
    }

    private boolean checkWhiteSpace (String line) {
        for(int i = 0; i < line.length(); i++){
            if(line.charAt(i) == ' '){
                return true;
            }
        }
        return false;
    }

    private boolean validateUsername() {
        String val = textUsername.getText().toString().trim();
        if (val.isEmpty()) {
            textUsername.setError("Field can not be empty");
            return false;
        } else if (val.length() > 20) {
            textUsername.setError("Username is too large!");
            return false;
        } else if (checkWhiteSpace(val)) {
            textUsername.setError("No White spaces are allowed!");
            return false;
        }else {
            textUsername.setError(null);
            return true;
        }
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
        } else {
            textEmail.setError(null);
            return true;
        }
    }

    private boolean validatePassword() {
        String val = textPassword.getText().toString().trim();
        if (val.isEmpty()) {
            textPassword.setError("Field can not be empty");
            return false;
        } else if(val.length() < 6){
            textPassword.setError("Password should contain 6 characters!");
            return false;
        }else {
            textPassword.setError(null);
            return true;
        }
    }

    private boolean validateRepeatPassword() {
        String val = textRepeatPassword.getText().toString().trim();
        if (val.isEmpty()) {
            textRepeatPassword.setError("Field can not be empty");
            return false;
        } else if(!val.equals(textPassword.getText().toString())){
            textRepeatPassword.setError("Passwords does not match!");
            return false;
        }else {
            textRepeatPassword.setError(null);
            return true;
        }
    }

    private boolean validateCheckBox() {
        if(!checkBox.isChecked()) {
            checkBox.setError("Agree Terms To Continue");
            return false;
        }
        checkBox.setError(null);
        return true;
    }
}