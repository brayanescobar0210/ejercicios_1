public class Estudiante {
    public String nombre = "Maria";
    public double nota = 3.8;

    // Metodo CON parametro - recibe double notaRecibida
    // Imprime: "Nota registrada: " + notaRecibida
    public void registrarNota(double notaRecibida) {
        System.out.println("Nota registrada: " + notaRecibida);
        this.nota = notaRecibida;
    }

    // Metodo SIN parametro - usa this.nombre y this.nota
    // Si this.nota >= 3.0 imprime: this.nombre + " APROBO"
    // Si no, imprime: this.nombre + " REPROBO"
    public void verificarEstado() {
        if (this.nota >= 3.0) {
            System.out.println(this.nombre + " APROBO");
        } else {
            System.out.println(this.nombre + " REPROBO");
        }
    }
}
