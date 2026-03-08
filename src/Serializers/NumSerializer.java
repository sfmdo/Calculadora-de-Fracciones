/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Serializers;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author sfmdo
 */
public class NumSerializer {
    private static final HashMap<Integer , String> numATexto = new HashMap<>(Map.ofEntries(
            Map.entry(0,""),//Vacio para que no afecte la cadena y no lanze error al leerlo
            Map.entry(1, "uno"),
            Map.entry(2, "dos"),
            Map.entry(3, "tres"),
            Map.entry(4, "cuatro"),
            Map.entry(5, "cinco"),
            Map.entry(6, "seis"),
            Map.entry(7, "siete"),
            Map.entry(8, "ocho"),
            Map.entry(9, "nueve"),
            Map.entry(10, "diez"),
            Map.entry(11, "once" ),
            Map.entry(12, "doce" ),
            Map.entry(13, "trece"),
            Map.entry(14, "catorce"),
            Map.entry(15, "quince"),
            Map.entry(16, "dieciseis"),
            Map.entry(17, "diecisiete"),
            Map.entry(18, "dieciocho"),
            Map.entry(19, "diecinueve"),
            Map.entry(20, "veinte"),
            Map.entry(21, "veintiuno"),
            Map.entry(22, "veintidos"),
            Map.entry(23, "veintitres"),
            Map.entry(24, "veinticuatro"),
            Map.entry(25, "veinticinco"),
            Map.entry(26, "veintiseis"),
            Map.entry(27, "veintisiete"),
            Map.entry(28, "veintiocho"),
            Map.entry(29, "veintinueve"),

            // Decenas
            Map.entry(30, "treinta"),
            Map.entry(40, "cuarenta"),
            Map.entry(50, "cincuenta"),
            Map.entry(60, "sesenta"),
            Map.entry(70, "setenta"),
            Map.entry(80, "ochenta"),
            Map.entry(90, "noventa"),

            // Centenas
            Map.entry(100, "ciento"),
            Map.entry(200, "doscientos"),
            Map.entry(300, "trescientos"),
            Map.entry(400, "cuatrocientos"),
            Map.entry(500, "quinientos"),
            Map.entry(600, "seiscientos"),
            Map.entry(700, "setecientos"),
            Map.entry(800, "ochocientos"),
            Map.entry(900, "novecientos"),

            //Mil
            Map.entry(1000, "mil")
    ));
    
    private static boolean verificarNum(Object entrada) {
        if (!(entrada instanceof Integer num)) {
                throw new IllegalArgumentException("Tipo de dato no válido. Se esperaba un entero.");
            }

        return numATexto.containsKey(num);
    }
    
    private static int[] separarEnBloques(int num) {
        verificarNum(num);
        int[] bloques = new int[2]; 
    
        bloques[0] = num % 1000;         // Unidades/Decenas/Centenas
        bloques[1] = (num / 1000) % 1000;  // Miles
    
        return bloques;
    }
    
    private static int[] descomponerBloque(int bloque) {
        int[] digitos = new int[3]; // [Centenas, Decenas, Unidades]
        int numActual = bloque;
        int divisor = 100;

        for (int i = 0; i < 3; i++) {
            if (i == 1 && numActual > 10 && numActual < 30) {
                digitos[1] = numActual; 
                digitos[2] = 0;        
                break;                 
            }

            digitos[i] = numActual - (numActual % divisor);
            numActual = numActual % divisor;
            divisor /= 10;
        }
        return digitos;
    }
    
    private static String traducirBloque(int[] digitos) {
 
        if (digitos[0] == 100 && digitos[1] == 0 && digitos[2] == 0) {
            return "cien";
        }
        String num = "";
        for (int i = 0; i < 3; i++) {
            if (digitos[i] != 0) {
                num += numATexto.get(digitos[i]) + " ";

                // Lógica de la "y": solo si es decena (i=1), es >= 30 y hay una unidad pendiente
                if (i == 1 && digitos[1] >= 30 && digitos[2] != 0) {
                    num += "y ";
                }
            }
        }
        return num;
    }
    
    private static String numATexto(int[] bloques){
        String num = "";
        int[] digitos = new int[3];
        if(bloques[1] != 0){
            digitos = descomponerBloque(bloques[1]);
            num += traducirBloque(digitos);
            num += " mil ";
        }
        if(bloques[0] != 0){
            digitos = descomponerBloque(bloques[0]);
            num += traducirBloque(digitos);
        }
        return num;
    }
    
    public static String convertirNumeroATexto(int numero) {
        String prefijo = "";
    
        if (numero < 0) {
            prefijo = "menos ";
            numero = numero * -1;
        }

        if (numero > 999999) {
            throw new IllegalArgumentException("Error: El número excede el límite máximo de 999,999.");
        }
    
        if (numero == 0) {
            return "cero";
        }

        int[] bloques = separarEnBloques(numero);
        return prefijo + numATexto(bloques).trim().replaceAll(" +", " ");
    }
    
}
