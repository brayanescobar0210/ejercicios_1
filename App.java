import java.util.Scanner;
public class App {
    
    public static void main(String[] args) throws Exception {
        Scanner sc= new Scanner(System.in);
        calculadora CA = new calculadora();
        PERSONA PS = new PERSONA();
        CuentaBancaria cuenta = new CuentaBancaria();
        Estudiante es = new Estudiante();
        Termometro te = new Termometro();
        Producto pro = new Producto();
        rectangulo rec = new rectangulo();


        //ejercicio persona
        PS.saludar("Brayan");
        PS.presentarse();
        //ejercicio calculadora
        double num1, num2;
        System.out.println("digite el primer numero");    
        num1 = sc.nextDouble();
        System.out.println("digite el segundo numero");
        num2 = sc.nextDouble();
        CA.Sumar(num1, num2);

        // Ejercicio Banco
        cuenta.depositar(200000.0);  
        cuenta.mostrarSaldo();       

        // Ejercicio Estudiante
        es.registrarNota(4.5);   
        es.verificarEstado();   

        // Ejercicio Termometro
        te.convertirAFahrenheit(100.0);  
        te.mostrarTemperatura();         

        // Ejercicio Producto
        pro.aplicarDescuento(100000.0, 20.0);  
        pro.mostrarInfo();                     

        // Ejercicio Rectangulo
        rec.Calculararea(3.0, 4.0);
        rec.Calculararea_sin();


    }
}
