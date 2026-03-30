public abstract class Função {
  protected double a;
  protected double b;
  protected double c;

  public Função(double a, double b, double c) {
    this.a = a;
    this.b = b;
    this.c = c;
  }

  public abstract double calcularDelta();
  public abstract void  calcularRaizes();

}
