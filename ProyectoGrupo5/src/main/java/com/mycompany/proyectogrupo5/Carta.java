/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectogrupo5;

/**
 *
 * @author escobe11
 */
public class Carta {

    private final Palo paloCarta;
    private final String nombreCarta;
    private final int valorNumerico; 
    public Carta(Palo palo, String nombre, int valorNumerico) {
        this.paloCarta = palo;
        this.nombreCarta = nombre;
        this.valorNumerico = valorNumerico;
    }

    // Getters para todos los atributos (palo, valor, nombre, valorNumerico)
    public Palo getPalo() { return paloCarta; }
    public String getNombre() { return nombreCarta; }
    public int getValorNumerico() { return valorNumerico; }
    public String getColor() { return paloCarta.getColor();}

    // Un método toString() es VITAL para depurar y mostrar en la GUI
    @Override
    public String toString() {
        return this.nombreCarta + this.paloCarta.getSimbolo(); // "A♥" o "K♠"
    }
}