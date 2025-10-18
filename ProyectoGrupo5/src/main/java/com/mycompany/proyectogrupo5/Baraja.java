/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectogrupo5;

/**
 *
 * @author escobe11
 */
import java.util.Collections;
import java.util.LinkedList;


public class Baraja {
    private final LinkedList<Carta> cartas; // Usamos LinkedList para la Caja (lista doble)

    public Baraja() {
        cartas = new LinkedList<>(); // Inicializamos la lista doble
        String[] nombres = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
        
        // Llenamos la lista con las 52 cartas (divididas en 4 palos)
        for (Palo palo : Palo.values()) {
            for (int i = 0; i < nombres.length; i++) {
                cartas.add(new Carta(palo, nombres[i], i + 1)); // Creamos las cartas y las añadimos a la lista
            }
        }
    }

    public void barajar() {
        Collections.shuffle(cartas); // Barajamos la lista de cartas
    }

    public LinkedList<Carta> getBaraja() {
        return cartas;  // Retornamos la baraja (Caja)
    }

    public int getSize() {
        return cartas.size();  // Devolvemos el tamaño de la baraja (52 cartas)
    }
}