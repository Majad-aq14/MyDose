/*
 * Projet : MyDose
 * Fichier : HistoriqueActivity.java
 * Description : Historique des prises avec filtre par date
 * Responsable(s) :
 * - AQIL Majda
 * - ELGHOMRI Fatima Zahra
 * - ELHICHEM Sara
 */
package com.example.mydose;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;

public class HistoriqueActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historique);
        setTitle(R.string.title_historique);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        ArrayList<String> prises = new ArrayList<>(Arrays.asList(
                "08:00  Doliprane  ✔ Pris",
                "13:00  Metformine  ✔ Pris",
                "20:00  Vitamine D  ✘ Oublié"));
        ListView list = findViewById(R.id.listHisto);
        list.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, prises));

        TextView tvDate = findViewById(R.id.tvDateChoisie);
        findViewById(R.id.btnDate).setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new DatePickerDialog(this, (view, y, m, d) ->
                    tvDate.setText(getString(R.string.label_date, d + "/" + (m + 1) + "/" + y)),
                    c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
        });

        findViewById(R.id.btnStats).setOnClickListener(v ->
                startActivity(new Intent(this, StatistiquesActivity.class)));
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}