package src;
import lib.Calculadora_202411250022;

public class Cliente_202411250022 {
    
    public static void main(String[] args) {
        Calculadora_202411250022 calc = new Calculadora_202411250022();

        double resultado = calc.add(5, 7);
        System.out.println("Resultado da soma pelo JAR: " + resultado);
    }
}
