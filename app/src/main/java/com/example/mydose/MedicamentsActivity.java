/*
 * Projet : MyDose
 * Fichier : MedicamentsActivity.java
 * Description : Liste, recherche et gestion des médicaments
 * Responsable(s) :
 * - AQIL Majda
 * - ELGHOMRI Fatima Zahra
 * - ELHICHEM Sara
 */
package com.example.mydose;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.PopupMenu;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MedicamentsActivity extends AppCompatActivity {

    private ArrayAdapter<Medicament> adapter;
    private final ArrayList<Medicament> affiches = new ArrayList<>();
    private EditText etSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_medicaments);
        setTitle(R.string.title_medicaments);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        etSearch = findViewById(R.id.etSearch);
        ListView list = findViewById(R.id.listMedicaments);
        adapter = new MedicamentAdapter(this, affiches);
        list.setAdapter(adapter);

        // Clic : ouvrir le détail avec putExtra
        list.setOnItemClickListener((parent, view, position, id) -> {
            Medicament m = affiches.get(position);
            Intent i = new Intent(this, DetailMedicamentActivity.class);
            i.putExtra("nom", m.getNom());
            i.putExtra("dosage", m.getDosage());
            i.putExtra("forme", m.getForme());
            i.putExtra("horaire", m.getHoraire());
            i.putExtra("stock", m.getStock());
            startActivity(i);
        });

        // Clic long : PopupMenu (Modifier / Supprimer)
        list.setOnItemLongClickListener((parent, view, position, id) -> {
            Medicament m = affiches.get(position);
            PopupMenu popup = new PopupMenu(this, view);
            popup.getMenuInflater().inflate(R.menu.menu_popup, popup.getMenu());
            popup.setOnMenuItemClickListener(item -> {
                if (item.getItemId() == R.id.popup_modifier) {
                    Intent i = new Intent(this, AddMedicamentActivity.class);
                    i.putExtra("index", DataStore.medicaments.indexOf(m));
                    startActivity(i);
                } else if (item.getItemId() == R.id.popup_supprimer) {
                    confirmerSuppression(m);
                }
                return true;
            });
            popup.show();
            return true;
        });

        // Recherche
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) { }
            @Override public void onTextChanged(CharSequence s, int a, int b, int c) { filtrer(); }
            @Override public void afterTextChanged(Editable s) { }
        });

        FloatingActionButton fab = findViewById(R.id.fabAddMedic);
        fab.setOnClickListener(v -> startActivity(new Intent(this, AddMedicamentActivity.class)));
    }

    private void filtrer() {
        String q = etSearch.getText().toString().toLowerCase().trim();
        affiches.clear();
        for (Medicament m : DataStore.medicaments) {
            if (m.getNom().toLowerCase().contains(q)) {
                affiches.add(m);
            }
        }
        adapter.notifyDataSetChanged();
    }

    private void confirmerSuppression(Medicament m) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_delete_title)
                .setMessage(R.string.dialog_delete_msg)
                .setPositiveButton(R.string.yes, (d, w) -> {
                    DataStore.medicaments.remove(m);
                    filtrer();
                })
                .setNegativeButton(R.string.no, null)
                .show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        filtrer(); // actualise après ajout / modification
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}