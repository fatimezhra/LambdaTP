package com.exemple;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Personnes {
    private String nom;
    private String prenom;
    private int age;
    
    public Personnes(String prenom, String nom, int age) {
        this.prenom = prenom;
        this.nom = nom;
        this.age = age;
    }
    
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public int getAge() { return age; }
    
    @Override
    public String toString() {
        return prenom + " " + nom + " (" + age + ")";
    }
}

public class ComparateurCompose {
    public static void main(String[] args) {
        List<Personnes> personnes = Arrays.asList(
            new Personnes("Jean", "Dupont", 30),
            new Personnes("Marie", "Martin", 25),
            new Personnes("Pierre", "Dupont", 40),
            new Personnes("Sophie", "Martin", 35),
            new Personnes("Paul", "Dupont", 20)
        );
        
        Comparator<Personnes> comparateur = Comparator
            .comparing(Personnes::getNom)
            .thenComparing(Personnes::getPrenom)
            .thenComparingInt(Personnes::getAge);
        
        System.out.println("Liste triée:");
        personnes.stream()
            .sorted(comparateur)
            .forEach(System.out::println);
        
        Comparator<Personnes> comparateurVariante = Comparator
            .comparing(Personnes::getNom)
            .thenComparing(Personnes::getAge, Comparator.reverseOrder());
        
        System.out.println("\nListe triée (variante):");
        personnes.stream()
            .sorted(comparateurVariante)
            .forEach(System.out::println);
    }
}