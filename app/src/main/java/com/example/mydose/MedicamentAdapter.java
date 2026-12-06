/*
 * Projet : MyDose
 * Fichier : MedicamentAdapter.java
 * Description : Adaptateur personnalisé affichant les médicaments en cartes
 * Responsable(s) :
 * - AQIL Majda
 * - ELGHOMRI Fatima Zahra
 * - ELHICHEM Sara
 */
package com.example.mydose;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

public class MedicamentAdapter extends ArrayAdapter<Medicament> {

    public MedicamentAdapter(Context context, List<Medicament> data) {
        super(context, 0, data);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_medicament, parent, false);
        }
        Medicament m = getItem(position);
        ((TextView) convertView.findViewById(R.id.tvInitiale))
                .setText(m.getNom().substring(0, 1).toUpperCase());
        ((TextView) convertView.findViewById(R.id.tvItemNom)).setText(m.getNom());
        ((TextView) convertView.findViewById(R.id.tvItemInfo))
                .setText(m.getDosage() + " · " + m.getForme());
        ((TextView) convertView.findViewById(R.id.tvItemHeure)).setText(m.getHoraire());
        return convertView;
    }
}