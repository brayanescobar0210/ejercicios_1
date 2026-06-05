class CuentaBancaria {
    public String titular = "Luis";
    public double saldo = 500000.0;

    // Metodo CON parametro - recibe double monto
    // Imprime: "Deposito realizado: " + monto
    public void depositar(double monto) {
        System.out.println("Deposito realizado: " + monto);
    }

    // Metodo SIN parametro - usa this.titular y this.saldo
    // Imprime: "Titular: " + this.titular + " | Saldo: " + this.saldo
    public void mostrarSaldo() {
        System.out.println("Titular: " + this.titular + " | Saldo: " + this.saldo);
    }
}


