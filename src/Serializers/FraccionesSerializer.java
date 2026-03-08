/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Serializers;
import java.util.HashMap;
import java.util.Map;
import Fracciones.Fraccion;
/**
 *
 * @author sfmdo
 */
public class FraccionesSerializer {
    private static final HashMap<Integer, String> denominadorATexto = new HashMap<>(Map.ofEntries(
            Map.entry(1, "enteros"),
            Map.entry(2, "medios"),
            Map.entry(3, "tercios"),
            Map.entry(4, "cuartos"),
            Map.entry(5, "quintos"),
            Map.entry(6, "sextos"),
            Map.entry(7, "séptimos"),
            Map.entry(8, "octavos"),
            Map.entry(9, "novenos"),
            Map.entry(10, "décimos"),
            Map.entry(11, "onceavos"),
            Map.entry(12, "doceavos"),
            Map.entry(13, "treceavos"),
            Map.entry(14, "catorceavos"),
            Map.entry(15, "quinceavos"),
            Map.entry(16, "dieciseisavos"),
            Map.entry(17, "diecisieteavos"),
            Map.entry(18, "dieciochoavos"),
            Map.entry(19, "diecinueveavos"),
            Map.entry(20, "veinteavos"),
            Map.entry(21, "veintiunavos"),
            Map.entry(22, "veintidosavos"),
            Map.entry(23, "veintitresavos"),
            Map.entry(24, "veinticuatroavos"),
            Map.entry(25, "veinticincoavos"),
            Map.entry(26, "veintiseisavos"),
            Map.entry(27, "veintisieteavos"),
            Map.entry(28, "veintiochoavos"),
            Map.entry(29, "veintinueveavos"),
            Map.entry(30, "treintavos"),
            Map.entry(40, "cuarentavos"),
            Map.entry(50, "cincuentavos"),
            Map.entry(60, "sesentavos"),
            Map.entry(70, "setentavos"),
            Map.entry(80, "ochentavos"),
            Map.entry(90, "noventavos"),
            Map.entry(100, "centésimas")
    ));
    
    public static String convertirFraccionATexto(Fraccion fraccion) {
        int num = fraccion.getNumerador();
        int den = fraccion.getDenominador();

        String textoNumerador = NumSerializer.convertirNumeroATexto(num);
        
        //para el un medio
        if (textoNumerador.equals("uno")) {
            textoNumerador = "un";
        }

        String textoDenominador = formatearDenominador(den);

        // si es 1, quitamos la s de al final de denominador, en el hashmap esta en plural
        if (num == 1 && textoDenominador.endsWith("s")) {
            textoDenominador = textoDenominador.substring(0, textoDenominador.length() - 1);
        }

        return textoNumerador + " " + textoDenominador;
    }

    private static String formatearDenominador(int denominador) {
        if (denominadorATexto.containsKey(denominador)) {
            return denominadorATexto.get(denominador);
        }

        String textoBase = NumSerializer.convertirNumeroATexto(denominador);
        String denominadorTexto = textoBase.replace(" y ", "i");

        // le quitamos la o al uno para que se muestre bien
        if (denominadorTexto.endsWith("uno")) {
            denominadorTexto = denominadorTexto.substring(0, denominadorTexto.length() - 1);
        }
        return (denominadorTexto + "avos").replace(" ","");
    }
}
    


