/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poligono;

/**
 *
 * @author daiane.rocha2
 */
public class Triangulo extends Poligono {
    private double base;
    private double altura; 
    
    public Triangulo(int numLados, double base, double altura) {
        super(numLados);
        this.base = base;
        this.altura = altura; 
    }

    @Override
    public double calcularArea() {
        return (base * altura) /2; 
    }
    
    
}
