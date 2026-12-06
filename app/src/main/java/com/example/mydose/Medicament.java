/*
 * Projet : MyDose
 * Fichier : Medicament.java
 * Description : Modèle représentant un médicament
 * Responsable(s) :
 * - AQIL Majda
 * - ELGHOMRI Fatima Zahra
 * - ELHICHEM Sara
 */
package com.example.mydose;

public class Medicament {
    private String nom;
    private String dosage;
    private String forme;
    private String horaire;
    private int stock;

    public Medicament(String nom, String dosage, String forme, String horaire, int stock) {
        this.nom = nom;
        this.dosage = dosage;
        this.forme = forme;
        this.horaire = horaire;
        this.stock = stock;
    }

    public String getNom() { return nom; }
    public String getDosage() { return dosage; }
    public String getForme() { return forme; }
    public String getHoraire() { return horaire; }
    public int getStock() { return stock; }

    @Override
    public String toString() {
        return nom + " " + dosage + " - " + horaire;
    }
}