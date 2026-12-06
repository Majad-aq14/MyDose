/*
 * Projet : MyDose
 * Fichier : DetailMedicamentActivity.java
 * Description : Affichage du détail d'un médicament
 * Responsable(s) :
 * - AQIL Majda
 * - ELGHOMRI Fatima Zahra
 * - ELHICHEM Sara
 */
package com.example.mydose;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class DetailMedicamentActivity extends AppCompatActivity {

    private String nom;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_medicament);
        setTitle(R.string.title_detail);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        nom = getIntent().getStringExtra("nom");
        String dosage = getIntent().getStringExtra("dosage");
        String forme = getIntent().getStringExtra("forme");
        String horaire = getIntent().getStringExtra("horaire");
        int stock = getIntent().getIntExtra("stock", 0);

        ((TextView) findViewById(R.id.tvNom)).setText(nom);
        ((TextView) findViewById(R.id.tvDosage)).setText(getString(R.string.dosage_label, dosage));
        ((TextView) findViewById(R.id.tvForme)).setText(getString(R.string.forme_label, forme));
        ((TextView) findViewById(R.id.tvHoraire)).setText(getString(R.string.horaire_label, horaire));
        ((TextView) findViewById(R.id.tvStock)).setText(getString(R.string.stock_label, stock));
        ((ProgressBar) findViewById(R.id.pbStock)).setProgress(stock);

        Button btnModifier = findViewById(R.id.btnModifier);
        Button btnSupprimer = findViewById(R.id.btnSupprimer);

        btnModifier.setOnClickListener(v -> {
            Intent i = new Intent(this, AddMedicamentActivity.class);
            i.putExtra("index", trouverIndex());
            startActivity(i);
            finish();
        });

        btnSupprimer.setOnClickListener(v ->
                new AlertDialog.Builder(this)
                        .setTitle(R.string.dialog_delete_title)
                        .setMessage(R.string.dialog_delete_msg)
                        .setPositiveButton(R.string.yes, (d, w) -> {
                            int idx = trouverIndex();
                            if (idx >= 0) DataStore.medicaments.remove(idx);
                            finish();
                        })
                        .setNegativeButton(R.string.no, null)
                        .show());
    }

    private int trouverIndex() {
        for (int i = 0; i < DataStore.medicaments.size(); i++) {
            if (DataStore.medicaments.get(i).getNom().equals(nom)) return i;
        }
        return -1;
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}