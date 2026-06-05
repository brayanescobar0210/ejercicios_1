import java.util.Scanner;
public class calculadora {
    Scanner sc = new Scanner(System.in);
    public double num1= 4;
    public double num2=2;
    private int y=0;

    public void Sumar(double num1 , double num2) {
        while(true){
        System.out.println("que quiere hacer: 1.sumar 2. restar 3. multiplicar 4.dividir 5.salir" );
        y = sc.nextInt();
        switch (y) {
            case 1:
                double suma=num1+num2;
                System.out.println(suma);
                return;
            case 2:
                double resta=num1-num2;
                System.out.println(resta);
                return;
            case 3:
                double multi=num1*num2;
                System.out.println(multi);
                return;
            case 4:

                double div=num1/num2;
                System.out.println(div);
                return;
            case 5:
                System.out.println("chao");
                return;
    }
    }
}

    }
