public class Termometro {
    public double celsius = 25.0;

    // Metodo CON parametro - recibe double celsius
    // Formula: fahrenheit = (celsius * 9/5) + 32
    // Imprime: celsius + " C = " + fahrenheit + " F"
    public void convertirAFahrenheit(double celsius) {
        double fahrenheit = (celsius * 9.0/5.0) + 32.0;
        System.out.println(celsius + " C = " + fahrenheit + " F");
    }

    // Metodo SIN parametro - usa this.celsius
    // Imprime: "Temperatura actual: " + this.celsius + " grados Celsius"
    public void mostrarTemperatura() {
        System.out.println("Temperatura actual: " + this.celsius + " grados Celsius");
    }
}
