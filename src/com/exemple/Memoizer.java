package com.exemple;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public class Memoizer {
    
    // CORRECTION : Déclaration des variables au niveau de la classe (static)
    // Cela permet aux lambdas de s'autoréférencer
    static Function<Integer, Long> fibonacci;
    static Function<Integer, Long> fibonacciMemoized;

    public static void main(String[] args) {
        
        // Initialisation de la version récursive simple
        fibonacci = n -> {
            if (n <= 1) return (long) n;
            // System.out.println("Calcul simple(" + n + ")"); // Optionnel, sinon ça pollue la console
            return fibonacci.apply(n - 1) + fibonacci.apply(n - 2);
        };
        
        // Initialisation de la version mémoïsée
        // La lambda interne appelle 'fibonacciMemoized' (la variable statique qui contient le cache)
        fibonacciMemoized = memoize(n -> {
            if (n <= 1) return (long) n;
            System.out.println("Calcul RÉEL de fibonacci(" + n + ")"); 
            return fibonacciMemoized.apply(n - 1) + fibonacciMemoized.apply(n - 2);
        });
        
        System.out.println("Version non-memoized (lente):");
        long start = System.currentTimeMillis();
        // On teste avec une petite valeur pour éviter d'attendre trop longtemps sans mémo
        System.out.println("fibonacci(10) = " + fibonacci.apply(10)); 
        System.out.println("Temps: " + (System.currentTimeMillis() - start) + "ms");
        
        System.out.println("\nVersion memoized (rapide):");
        start = System.currentTimeMillis();
        System.out.println("fibonacci(10) = " + fibonacciMemoized.apply(10));
        System.out.println("Temps: " + (System.currentTimeMillis() - start) + "ms");
        
        System.out.println("\nDeuxième appel memoized (instantané):");
        start = System.currentTimeMillis();
        System.out.println("fibonacci(10) = " + fibonacciMemoized.apply(10));
        System.out.println("Temps: " + (System.currentTimeMillis() - start) + "ms");
    }
    
    public static <T, R> Function<T, R> memoize(Function<T, R> function) {
        Map<T, R> cache = new ConcurrentHashMap<>();
        return input -> cache.computeIfAbsent(input, function);
    }
}