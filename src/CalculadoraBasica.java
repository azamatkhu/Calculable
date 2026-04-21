public class CalculadoraBasica implements Calculable{
    // Utilizamos un switch para crear multiples opciones de operaciones
    @Override
    public void calcular(double a, double b, String operacion) {
            switch(operacion) {
                case "sumar":
                    System.out.println(a + b);
                    break;
                case "restar":
                    System.out.println(a - b);
                    break;
                case "multiplicar":
                    System.out.println(a * b);
                    break;
                case "dividir":
                    // Si el segundo divisor es 0, sale un error que no se puede dividir por zero
                    if (b == 0){
                        System.out.println("No se puede dividir por zero");
                        break;
                    }
                    System.out.println(a / b);
                    break;
                default:
                    System.out.println("Operacion no es valida");
                    break;
            }
    }
}

