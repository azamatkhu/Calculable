import java.util.Scanner;

public class MainCalculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime el valor 1: ");

        int num1 = sc.nextInt();
        System.out.println("Dime el valor 2: ");

        int num2 = sc.nextInt();
        System.out.println("Dime que calculadora utilizas: ");
        System.out.println("1. Calculadora Basica");
        System.out.println("2. Calculadora Cientifica");

        int opcion = sc.nextInt();

        // Limpiamos el buffer
        sc.nextLine();

        // Tenemos dos calculadoras, asi que utilizo un scanner para eligir una de ellas.
        if (opcion == 1){
            CalculadoraBasica calcBas = new CalculadoraBasica();
            System.out.println("Que operacion? ");
            String operacion = sc.nextLine();

            calcBas.calcular(num1, num2, operacion);

        } else if(opcion == 2){
            CalculadoraCientifica calcCien = new CalculadoraCientifica();

            System.out.println("Que operacion? ");
            String operacion = sc.nextLine();

            calcCien.calcular(num1, num2, operacion);
        } else {
            System.out.println("No existe esta opcion!");
        }

        sc.close();
    }
}
