/*
 * Projet : MyDose
 * Fichier : RegisterActivity.java
 * Description : Inscription d'un patient avec validation des saisies
 * Responsable(s) :
 * - AQIL Majda
 * - ELGHOMRI Fatima Zahra
 * - ELHICHEM Sara
 */
package com.example.mydose;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        setTitle(R.string.register_title);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        EditText etNom = findViewById(R.id.etRegNom);
        EditText etEmail = findViewById(R.id.etRegEmail);
        EditText etPassword = findViewById(R.id.etRegPassword);
        EditText etConfirm = findViewById(R.id.etRegConfirm);

        findViewById(R.id.btnRegister).setOnClickListener(v -> {
            String nom = etNom.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString();
            String confirm = etConfirm.getText().toString();

            if (nom.isEmpty()) {
                etNom.setError(getString(R.string.err_name));
                return;
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError(getString(R.string.err_email));
                return;
            }
            if (password.length() < 6) {
                etPassword.setError(getString(R.string.err_password));
                return;
            }
            if (!password.equals(confirm)) {
                etConfirm.setError(getString(R.string.err_confirm));
                return;
            }
            if (DataStore.emailExists(email)) {
                etEmail.setError(getString(R.string.err_exists));
                return;
            }
            DataStore.users.add(new User(nom, email, password));
            Toast.makeText(this, R.string.msg_account_created, Toast.LENGTH_SHORT).show();
            finish();
        });

        findViewById(R.id.tvGoLogin).setOnClickListener(v -> finish());
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}