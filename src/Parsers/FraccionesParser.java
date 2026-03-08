/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Parsers;
import Fracciones.Fraccion;
import java.util.HashMap;
import java.util.Map;
/**
 *
 * @author sfmdo
 */
public class FraccionesParser {
    
    private static final HashMap<String, Integer> textoADenominador = new HashMap<>(Map.ofEntries(
            // Del 2 al 10
            Map.entry("enteros", 1),
            Map.entry("medios", 2),
            Map.entry("tercios", 3),
            Map.entry("cuartos", 4),
            Map.entry("quintos", 5),
            Map.entry("sextos", 6),
            Map.entry("séptimos", 7),
            Map.entry("octavos", 8),
            Map.entry("novenos", 9),
            Map.entry("decimos", 10),

            // Del 11 al 29
            Map.entry("onceavos", 11),
            Map.entry("doceavos", 12),
            Map.entry("treceavos", 13),
            Map.entry("catorceavos", 14),
            Map.entry("quinceavos", 15),
            Map.entry("dieciseisavos", 16),
            Map.entry("diecisieteavos", 17),
            Map.entry("dieciochoavos", 18),
            Map.entry("diecinueveavos", 19),
            Map.entry("veinteavos", 20),
            Map.entry("veintiunavos", 21),
            Map.entry("veintidosavos", 22),
            Map.entry("veintitresavos", 23),
            Map.entry("veinticuatroavos", 24),
            Map.entry("veinticincoavos", 25),
            Map.entry("veintiseisavos", 26),
            Map.entry("veintisieteavos", 27),
            Map.entry("veintiochoavos", 28),
            Map.entry("veintinueveavos", 29),
            // Decenas hasta el 100
            Map.entry("treintavos", 30),
            Map.entry("cuarentavos", 40),
            Map.entry("cincuentavos", 50),
            Map.entry("sesentavos", 60),
            Map.entry("setentavos", 70),
            Map.entry("ochentavos", 80),
            Map.entry("noventavos", 90),
            Map.entry("centesimas", 100)
    ));
    
    private static String[] separarFraccion(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("El texto de la fracción está vacio.");
        }

        //minúsculas y quitar espacios dobles
        texto = texto.toLowerCase().trim().replaceAll(" +", " ");
        String[] palabras = texto.split(" ");

        //minimo 2 palabras 
        if (palabras.length < 2) {
            throw new IllegalArgumentException(
                "Fracción incompleta ('" + texto + "'). Se necesita al menos un numerador y un denominador."
            );
        }

        String denominador = palabras[palabras.length - 1];

        String numerador = "";
        for (int i = 0; i < palabras.length - 1; i++) {
            numerador += palabras[i] + " ";
        }
        numerador = numerador.trim();

        // Retornamos el arreglo mágico
        return new String[]{numerador, denominador};
    }
    
    private static boolean verificarDenominador(String denominador) {
        if (denominador == null || denominador.trim().isEmpty()) {
            throw new IllegalArgumentException("El denominador no puede ser nulo ni estar vacío.");
        }
        
        denominador = denominador.toLowerCase().trim();
        
        if (textoADenominador.containsKey(denominador)) {
            return true;
        }

        if (!denominador.endsWith("avos")) {
            throw new IllegalArgumentException(
                "Denominador no reconocido ('" + denominador + "'). " +
                "Debe ser una fracción base (ej. medios, décimos) o terminar en 'avos' (ej. treintaicuatroavos)."
            );
        }

        return true;
    }
    
    private static int parseDenominador(String denominador) {
        denominador = denominador.toLowerCase();
        
        
        if (textoADenominador.containsKey(denominador)) {
            return textoADenominador.get(denominador);
        }
        
        
        
        if (denominador.endsWith("avos")) {
            
            String textoNumerico = denominador.substring(0, denominador.length() - 4);
            //transformar decenas
            textoNumerico = textoNumerico.replace("treintai", "treinta y ")//trein
                                         .replace("cuarentai", "cuarenta y ")
                                         .replace("cincuentai", "cincuenta y ")
                                         .replace("sesentai", "sesenta y ")
                                         .replace("setentai", "setenta y ")
                                         .replace("ochentai", "ochenta y ")
                                         .replace("noventai", "noventa y ");
            //transformar el uno
            if (textoNumerico.endsWith("un")) {
                textoNumerico += "o"; 
            }
        int valor = NumParser.convertirTextoANumero(textoNumerico);
        
        if (valor > 99) {
            throw new IllegalArgumentException("El denominador ingresado no puede ser mayor a 99.");
        }
        return valor;
        }
        throw new IllegalArgumentException("El denominador no es válido: " + denominador);
    }
    
    private static int parseNumerador(String numerador) {
        numerador = numerador.toLowerCase().trim();
        int v;
        try{
            int valor = NumParser.convertirTextoANumero(numerador);
            v = valor;
        }catch (Exception e) {
            throw new IllegalArgumentException(
                "Error al procesar el numerador ('" + numerador + "'). Verifica que esté bien escrito."
            );
        }
        if(v > 99){
                throw new IllegalArgumentException(
                "El numerador no puede ser mayor a 99"
                );
        }
        return v;
    }
    
    public static Fraccion convertirTextoAFraccion(String textoFraccion) {
        String[] partes = separarFraccion(textoFraccion);
        String textoNumerador = partes[0];
        String textoDenominador = partes[1];
        //Lo dejamos en plural
        if (!textoDenominador.endsWith("s")) {
            textoDenominador = textoDenominador + "s";
        }
        verificarDenominador(textoDenominador);

        int numerador = parseNumerador(textoNumerador);
        int denominador = parseDenominador(textoDenominador);

        Fraccion fraccion = new Fraccion(numerador, denominador);
        return fraccion;
    }
}
