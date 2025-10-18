/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectogrupo5;

/**
 *
 * @author escobe11
 */
public enum Palo {
    CORAZONES("♥", "Rojo"),
    DIAMANTES("♦", "Rojo"),
    PICAS("♠", "Negro"),
    TREBOLES("♣", "Negro");
    
    private final String simbolo;
    private final String color;

    Palo(String simbolo, String color) {
        this.simbolo = simbolo;
        this.color = color;
    }
    
    public String getSimbolo() { return simbolo; }
    public String getColor() { return color; }
    
    @Override
    public String toString() {
        return simbolo;
    }

    
}