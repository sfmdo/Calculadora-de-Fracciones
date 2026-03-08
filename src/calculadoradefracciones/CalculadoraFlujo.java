/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculadoradefracciones;
import Fracciones.Fraccion;
import Serializers.FraccionesSerializer;
import Parsers.FraccionesParser;
/**
 *
 * @author sfmdo
 */
public class CalculadoraFlujo {
    
    public static String procesarFrase(String fraseCompleta) {
        fraseCompleta = fraseCompleta.toLowerCase().trim();
        
        String[] operadores = {"mas", "menos", "por", "entre"};
        String operadorEncontrado = "";

        for (String op : operadores) {
            if (fraseCompleta.contains(" " + op + " ")) {
                operadorEncontrado = op;
                break;
            }
        }

        if (operadorEncontrado.isEmpty()) {
            throw new IllegalArgumentException("No se encontró una operación válida (mas, menos, por, entre).");
        }

        String[] partes = fraseCompleta.split(" " + operadorEncontrado + " ");
        
        Fraccion f1 = FraccionesParser.convertirTextoAFraccion(partes[0]);
        Fraccion f2 = FraccionesParser.convertirTextoAFraccion(partes[1]);

        Fraccion resultado = null;
        switch (operadorEncontrado) {
            case "mas" -> resultado = Fraccion.sumar(f1, f2);
            case "menos" -> resultado = Fraccion.restar(f1, f2);
            case "por" -> resultado = Fraccion.multiplicar(f1, f2);
            case "entre" -> resultado = Fraccion.dividir(f1, f2);
        }

        return FraccionesSerializer.convertirFraccionATexto(resultado);
    }
}
    
