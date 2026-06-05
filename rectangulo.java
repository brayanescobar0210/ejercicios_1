public class rectangulo {
    public double base=3.0;
    public double altura=4.0;

    public void Calculararea(double base, double altura){
        double resultado_area = base * altura;
        System.out.println("el area del rectangulo es " + resultado_area);
    }
    public void Calculararea_sin() {
        double resultado_area = this.base * this.altura;
        System.out.println("el area del rectangulo es " + resultado_area);
    }
}
