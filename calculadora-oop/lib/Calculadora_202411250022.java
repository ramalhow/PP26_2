package lib;

public class Calculadora_202411250022 {

   public double add(double a, double b) {
      return a + b;
   }

   public double sub(double a, double b) {
      return a - b;
   }

   public double mul(double a, double b) {
      return a * b;
   }

   public double div(double a, double b) {
      try {
         if (b == 0) {
            throw new ArithmeticException("Divisão por zero não é permitida.");
         }
         return a / b;

      } catch (ArithmeticException e) {
         System.out.println(e.getMessage());
         return Double.NaN; // Retorna NaN para indicar erro na divisão
      }
   }
}