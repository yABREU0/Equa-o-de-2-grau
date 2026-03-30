public class Main {
  public static void main(String[] args) {
   FunçãoQuadratica f = new FunçãoQuadratica(3, -7, 2);
   System.out.println("Delta = " + f.calcularDelta());
   f.calcularRaizes();
   double resultado = f.calcular(2);
   System.out.println("f(2) = " + resultado );

  }
 
}
