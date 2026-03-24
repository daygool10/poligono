/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poligono;

/**
 *
 * @author daiane.rocha2
 */
public class Quadrado extends Poligono{
    private double tamanhoLado;

    public Quadrado(int numLados, double tamanhoLado) {
        super(numLados);
        this.tamanhoLado = tamanhoLado;
    }

    @Override
    public double calcularArea() {
        return tamanhoLado * tamanhoLado;
        
    }
    
}
