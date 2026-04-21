public class CalculadoraCientifica implements Calculable{
    // Utilizamos un switch para crear multiples opciones de operaciones
    @Override
    public void calcular(double a, double b, String operacion) {
        switch(operacion) {
            case "potencia":
                System.out.println("Resultado de potencia " + Math.pow(a, b));
                break;
            case "raiz":
                System.out.println("Resultado de raiz " + Math.sqrt(a));
                break;
            case "logaritmo":
                System.out.println("Resultado de logaritmo " + Math.log(a));
                break;
            default:
                System.out.println("Operacion no es valida");
                break;
        }

    }
}
