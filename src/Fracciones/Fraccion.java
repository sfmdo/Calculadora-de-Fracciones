/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Fracciones;

/**
 *
 * @author sfmdo
 */
public class Fraccion {
    private int numerador;
    private int denominador;

    public Fraccion(){}

    public Fraccion(int numerador, int denominador) {
        this.numerador = numerador;
        if (denominador == 0) {
            throw new IllegalArgumentException("El denominador no puede ser cero.");
        }
        this.denominador = denominador;
    }

    public int getNumerador() {
        return numerador;
    }

    public void setNumerador(int numerador){
        this.numerador = numerador;
    }

    public int getDenominador() {
        return denominador;
    }

    public void setDenominador(int denominador) {
        if (denominador == 0) {
            throw new IllegalArgumentException("El denominador no puede ser cero.");
        }
        this.denominador = denominador;
    }
    
    public static Fraccion sumar(Fraccion f1, Fraccion f2) {
        int num = (f1.numerador * f2.denominador) + (f1.denominador * f2.numerador);
        int den = f1.denominador * f2.denominador;
        return new Fraccion(num, den);
    }

    public static Fraccion restar(Fraccion f1, Fraccion f2) {
        int num = (f1.numerador * f2.denominador) - (f1.denominador * f2.numerador);
        int den = f1.denominador * f2.denominador;
        return new Fraccion(num, den);
    }

    public static Fraccion multiplicar(Fraccion f1, Fraccion f2) {
        int num = f1.numerador * f2.numerador;
        int den = f1.denominador * f2.denominador;
        return new Fraccion(num, den);
    }

    public static Fraccion dividir(Fraccion f1, Fraccion f2) {
        if (f2.numerador == 0) {
            throw new IllegalArgumentException("No se puede dividir entre una fraccion con numerador cero.");
        }
        int num = f1.numerador * f2.denominador;
        int den = f1.denominador * f2.numerador;
        return new Fraccion(num, den);
    }
}
