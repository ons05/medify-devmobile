package com.example.medical1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SignUp extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign);

        // Inscription
        findViewById(R.id.signUpButton).setOnClickListener(v -> {
            String name = ((EditText) findViewById(R.id.nameEditText)).getText().toString();
            String email = ((EditText) findViewById(R.id.emailEditText)).getText().toString();
            String password = ((EditText) findViewById(R.id.passwordEditText)).getText().toString();

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Remplissez tous les champs", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Inscription réussie!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, MainActivity.class));
                finish();
            }
        });

        // Connexion
        findViewById(R.id.loginText).setOnClickListener(v -> {
            startActivity(new Intent(this, Login.class));
            finish();
        });
    }
}