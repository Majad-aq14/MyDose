/*
 * Projet : MyDose
 * Fichier : User.java
 * Description : Modèle d'un patient (compte et ses médicaments)
 * Responsable(s) :
 * - AQIL Majda
 * - ELGHOMRI Fatima Zahra
 * - ELHICHEM Sara
 */
package com.example.mydose;

import java.util.ArrayList;

public class User {
    private final String nom;
    private final String email;
    private final String password;
    private final ArrayList<Medicament> medicaments = new ArrayList<>();

    public User(String nom, String email, String password) {
        this.nom = nom;
        this.email = email;
        this.password = password;
    }

    public String getNom() { return nom; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public ArrayList<Medicament> getMedicaments() { return medicaments; }
}