/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poligono;

/**
 *
 * @author daiane.rocha2
 */
public class TrianguloRetangulo extends Triangulo implements Retangulo{
    private double catetoAdj;
    private double catetoOpo; 

    public TrianguloRetangulo(int numLados, double base, double altura) {
        super(numLados, base, altura);
    }

    @Override
    public void setCatetos(double catetoAdj, double catetoOpo) {
        this.catetoAdj = catetoAdj; 
        this.catetoOpo = catetoOpo; 
    }

    @Override
    public double calcularHipotenusa() {
        return Math.sqrt(Math.pow(catetoAdj, 2)+ Math.pow(catetoOpo, 2));
    }
    
}
