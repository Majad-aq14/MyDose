/*
 * Projet : MyDose
 * Fichier : DataStore.java
 * Description : Données fictives : comptes patients et médicaments
 * Responsable(s) :
 * - AQIL Majda
 * - ELGHOMRI Fatima Zahra
 * - ELHICHEM Sara
 */
package com.example.mydose;

import java.util.ArrayList;
import java.util.Arrays;

public class DataStore {
    public static ArrayList<User> users = new ArrayList<>();
    public static User currentUser;
    public static ArrayList<Medicament> medicaments = new ArrayList<>();

    static {
        User demo = new User("Majda Aqil", "majda@mydose.ma", "123456");
        demo.getMedicaments().addAll(Arrays.asList(
                new Medicament("Doliprane", "500 mg", "Comprimé", "08:00", 20),
                new Medicament("Metformine", "850 mg", "Comprimé", "13:00", 8),
                new Medicament("Vitamine D", "1000 UI", "Gélule", "20:00", 30),
                new Medicament("Amoxicilline", "1 g", "Comprimé", "12:00", 5)));
        users.add(demo);
    }

    public static boolean emailExists(String email) {
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(email)) return true;
        }
        return false;
    }

    public static boolean login(String email, String password) {
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(email) && u.getPassword().equals(password)) {
                currentUser = u;
                medicaments = u.getMedicaments();
                return true;
            }
        }
        return false;
    }

    public static void logout() {
        currentUser = null;
        medicaments = new ArrayList<>();
    }
}