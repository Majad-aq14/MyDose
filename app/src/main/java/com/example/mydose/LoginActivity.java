/*
 * Projet : MyDose
 * Fichier : LoginActivity.java
 * Description : Connexion du patient avec validation des saisies
 * Responsable(s) :
 * - AQIL Majda
 * - ELGHOMRI Fatima Zahra
 * - ELHICHEM Sara
 */
package com.example.mydose;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        setTitle(R.string.login_title);

        EditText etEmail = findViewById(R.id.etEmail);
        EditText etPassword = findViewById(R.id.etPassword);

        findViewById(R.id.btnLogin).setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString();

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError(getString(R.string.err_email));
                return;
            }
            if (password.length() < 6) {
                etPassword.setError(getString(R.string.err_password));
                return;
            }
            if (DataStore.login(email, password)) {
                Intent i = new Intent(this, MainActivity.class);
                i.putExtra("nom", DataStore.currentUser.getNom());
                startActivity(i);
                finish();
            } else {
                Toast.makeText(this, R.string.err_login, Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.tvGoRegister).setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
    }
}