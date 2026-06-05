public class Producto {
    public String nombre = "Camisa";
    public double precio = 80000.0;

    // Metodo CON parametros - recibe double precio y double descuento (porcentaje)
    // Formula: precioFinal = precio - (precio * descuento / 100)
    // Imprime: "Precio final: " + precioFinal
    public void aplicarDescuento(double precio, double descuento) {
        double precioFinal = precio - (precio * descuento / 100.0);
        System.out.println("Precio final: " + precioFinal);
    }

    // Metodo SIN parametro - usa this.nombre y this.precio
    // Imprime: "Producto: " + this.nombre + " | Precio base: " + this.precio
    public void mostrarInfo() {
        System.out.println("Producto: " + this.nombre + " | Precio base: " + this.precio);
    }
}
