/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Parsers;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author sfmdo
 */
public class NumParser {
    private static final HashMap<String, Integer> textoANum = new HashMap<>(Map.ofEntries(
            Map.entry("cero",0),
            Map.entry("un", 1),
            Map.entry("uno", 1),
            Map.entry("dos", 2),
            Map.entry("tres", 3),
            Map.entry("cuatro", 4),
            Map.entry("cinco", 5),
            Map.entry("seis", 6),
            Map.entry("siete", 7),
            Map.entry("ocho", 8),
            Map.entry("nueve", 9),
            Map.entry("diez", 10),
            Map.entry("once", 11),
            Map.entry("doce", 12),
            Map.entry("trece", 13),
            Map.entry("catorce", 14),
            Map.entry("quince", 15),
            Map.entry("dieciseis", 16),
            Map.entry("diecisiete", 17),
            Map.entry("dieciocho", 18),
            Map.entry("diecinueve", 19),
            Map.entry("veinte", 20),
            Map.entry("veintiuno", 21),
            Map.entry("veintidos", 22),
            Map.entry("veintitres", 23),
            Map.entry("veinticuatro", 24),
            Map.entry("veinticinco", 25),
            Map.entry("veintiseis", 26),
            Map.entry("veintisiete", 27),
            Map.entry("veintiocho", 28),
            Map.entry("veintinueve", 29),

            // Decenas
            Map.entry("treinta", 30),
            Map.entry("cuarenta", 40),
            Map.entry("cincuenta", 50),
            Map.entry("sesenta", 60),
            Map.entry("setenta", 70),
            Map.entry("ochenta", 80),
            Map.entry("noventa", 90),

            // Centenas
            Map.entry("cien", 100),
            Map.entry("ciento", 100),
            Map.entry("doscientos", 200),
            Map.entry("trescientos", 300),
            Map.entry("cuatrocientos", 400),
            Map.entry("quinientos", 500),
            Map.entry("seiscientos", 600),
            Map.entry("setecientos", 700),
            Map.entry("ochocientos", 800),
            Map.entry("novecientos", 900),

            //Mil
            Map.entry("mil", 1000)
    ));
    
     //Verifica que sea un numero o un y para separar los numeros
    private static boolean verificarTexto(String num){
        try{
            if(num.equals("y")){
                return true;
            }if(num.equals("ceravo")){
                System.out.println("El denominador no puede ser cero");
            return false;
            }
            return textoANum.get(num) != null;
        }catch(Exception e){
            System.out.println("El dato " + num + "no es un numero o lleva acentos");
            return false;
        }
    }
    
    private static int obtenerNum(String num){
        String numLowers = num.toLowerCase();
        if(verificarTexto(numLowers)){
            if(numLowers.equals("y")){
                return 0;
            }                     //4
            return textoANum.get(numLowers);
        }
        throw new IllegalArgumentException("La palabra '" + num + "' no es válida, no existe o tiene acentos.");
    }
    
    public static int convertirTextoANumero(String texto) {
        int num = 0;
        String[] palabras = texto.split(" ");
        int i = 0;
        
        int numActual = obtenerNum(palabras[i]);
        if(numActual == 1000){
            num += numActual;
            i++;
        }
        
        int palabrasLeght = palabras.length;
        
        while(i < palabrasLeght) {
            
            numActual = obtenerNum(palabras[i]);
            
            if(i + 1 < palabrasLeght){
                if(obtenerNum(palabras[i+1]) == 1000){
                    numActual *= 1000;
                    i++; 
                }
            }
            num += numActual;
            i++;
        }
        
        return num;
    }
}
