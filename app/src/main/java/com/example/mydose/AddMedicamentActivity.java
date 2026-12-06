/*
 * Projet : MyDose
 * Fichier : AddMedicamentActivity.java
 * Description : Ajout et modification d'un médicament
 * Responsable(s) :
 * - AQIL Majda
 * - ELGHOMRI Fatima Zahra
 * - ELHICHEM Sara
 */
package com.example.mydose;

import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddMedicamentActivity extends AppCompatActivity {

    private EditText etNom, etDosage;
    private Spinner spForme;
    private TextView tvHeure;
    private String heure = "08:00";
    private int index = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_medicament);
        setTitle(R.string.title_add);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        etNom = findViewById(R.id.etNom);
        etDosage = findViewById(R.id.etDosage);
        spForme = findViewById(R.id.spForme);
        tvHeure = findViewById(R.id.tvHeure);
        Button btnHeure = findViewById(R.id.btnHeure);
        Button btnSave = findViewById(R.id.btnSave);

        String[] formes = {"Comprimé", "Gélule", "Sirop", "Injection"};
        spForme.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, formes));

        // Mode modification
        index = getIntent().getIntExtra("index", -1);
        if (index >= 0) {
            Medicament m = DataStore.medicaments.get(index);
            etNom.setText(m.getNom());
            etDosage.setText(m.getDosage());
            heure = m.getHoraire();
            tvHeure.setText("Heure : " + heure);
            for (int i = 0; i < formes.length; i++) {
                if (formes[i].equals(m.getForme())) spForme.setSelection(i);
            }
        }

        btnHeure.setOnClickListener(v ->
                new TimePickerDialog(this, (view, h, min) -> {
                    heure = String.format("%02d:%02d", h, min);
                    tvHeure.setText("Heure : " + heure);
                }, 8, 0, true).show());

        btnSave.setOnClickListener(v -> {
            String nom = etNom.getText().toString().trim();
            String dosage = etDosage.getText().toString().trim();
            if (nom.isEmpty() || dosage.isEmpty()) {
                Toast.makeText(this, R.string.msg_champs, Toast.LENGTH_SHORT).show();
                return;
            }
            Medicament m = new Medicament(nom, dosage,
                    spForme.getSelectedItem().toString(), heure, 20);
            if (index >= 0) {
                DataStore.medicaments.set(index, m);
            } else {
                DataStore.medicaments.add(m);
            }
            Toast.makeText(this, R.string.msg_saved, Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}