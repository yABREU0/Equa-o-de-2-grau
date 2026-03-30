public class FunçãoQuadratica extends Função implements FunçãoInterface {
 public FunçãoQuadratica(double a, double b, double c) {
  super(a,b,c);

 }
 @Override
 public double calcularDelta() {
  return (b*b) - (4*a*c);
}
@Override
 public void calcularRaizes() {
  double delta = calcularDelta();
  if (delta < 0) {
   System.out.println("Nao existem raizes reais.");
} else {
 double x1 = (-b + Math.sqrt(delta)) / (2 * a);
 double x2 = (-b - Math.sqrt(delta)) / (2 * a);

 System.out.println("x1 = " + x1);
 System.out.println("x2 = " + x2);


}
}
@Override
public double calcular(double x) {
 return ( a*x*x) + (b*x) + c;

}

}
  