    public class PERSONA{
    public String nombre="";
    public int edad = 25;

    // Imprime: "Hola, me llamo: " + nombre
    public void saludar(String nombre) {
            this.nombre = nombre;
            System.out.println("Hola, me llamo: " + nombre);
    }

    // Imprime: "Me llamo: " + this.nombre + ", tengo: " + this.edad + " anios"
    public void presentarse() {
            System.out.println("Me llamo: " + this.nombre + ", tengo: " + this.edad + " anios");
    }
}
