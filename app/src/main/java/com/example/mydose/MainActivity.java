/*
 * Projet : MyDose
 * Fichier : MainActivity.java
 * Description : Écran d'accueil - prises du jour
 * Responsable(s) :
 * - AQIL Majda
 * - ELGHOMRI Fatima Zahra
 * - ELHICHEM Sara
 */
package com.example.mydose;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MyDose_Cycle";
    private ArrayAdapter<Medicament> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setTitle(R.string.title_today);
        Log.d(TAG, "onCreate");

        // Sécurité : si aucun patient connecté, retour à la connexion
        if (DataStore.currentUser == null) {
            Intent i = new Intent(this, LoginActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(i);
            finish();
            return;
        }

        TextView tvDate = findViewById(R.id.tvDate);
        tvDate.setText(new SimpleDateFormat("EEEE d MMMM yyyy", Locale.FRANCE).format(new Date()));
        TextView tvHello = findViewById(R.id.tvHello);
        tvHello.setText(getString(R.string.hello_user, DataStore.currentUser.getNom()));

        ListView listPrises = findViewById(R.id.listPrises);
        adapter = new MedicamentAdapter(this, DataStore.medicaments);
        listPrises.setAdapter(adapter);
        listPrises.setOnItemClickListener((parent, view, position, id) ->
                Toast.makeText(this, R.string.msg_pris, Toast.LENGTH_SHORT).show());

        FloatingActionButton fab = findViewById(R.id.fabAdd);
        fab.setOnClickListener(v -> startActivity(new Intent(this, AddMedicamentActivity.class)));

        Button btnMedic = findViewById(R.id.btnNavMedic);
        Button btnHisto = findViewById(R.id.btnNavHisto);
        Button btnSettings = findViewById(R.id.btnNavSettings);
        btnMedic.setOnClickListener(v -> startActivity(new Intent(this, MedicamentsActivity.class)));
        btnHisto.setOnClickListener(v -> startActivity(new Intent(this, HistoriqueActivity.class)));
        btnSettings.setOnClickListener(v -> startActivity(new Intent(this, ParametresActivity.class)));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_settings) {
            startActivity(new Intent(this, ParametresActivity.class));
            return true;
        } else if (item.getItemId() == R.id.action_about) {
            Toast.makeText(this, R.string.about_msg, Toast.LENGTH_SHORT).show();
            return true;
        } else if (item.getItemId() == R.id.action_logout) {
            DataStore.logout();
            Intent i = new Intent(this, LoginActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(i);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override protected void onStart()   { super.onStart();   Log.d(TAG, "onStart"); }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume");
        if (adapter != null) adapter.notifyDataSetChanged();
    }

    @Override protected void onPause()   { super.onPause();   Log.d(TAG, "onPause"); }
    @Override protected void onStop()    { super.onStop();    Log.d(TAG, "onStop"); }
    @Override protected void onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy"); }
}