/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadoradefracciones;
import Fracciones.Fraccion;
import Serializers.FraccionesSerializer;
import java.util.Scanner;
/**
 *
 * @author sfmdo
 */
public class CalculadoraDeFracciones {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try (Scanner leer = new Scanner(System.in)) {
            boolean operacionCompletada = false;
            
            System.out.println("Calculadora de fracciones con lenguaje natural");
            System.out.println("Ejemplo: 'un cuarto mas dos quintos'");
            
            while (!operacionCompletada) {
                System.out.print("\nIntroduce tu operación: ");
                String entrada = leer.nextLine();
                
                try {
                    // Llamamos a tu controlador que orquesta todo
                    String resultado = CalculadoraFlujo.procesarFrase(entrada);
                    
                    System.out.println("");
                    System.out.println("RESULTADO: " + resultado);
                    System.out.println("");
                    
                    operacionCompletada = true;
                    System.out.println("¡Operación realizada con éxito! Cerrando programa...");
                    
                } catch (Exception e) {
                    System.out.println("ERROR: " + e.getMessage());
                    System.out.println("Por favor, intenta de nuevo.");
                }
            }
        }

    }
    
}
