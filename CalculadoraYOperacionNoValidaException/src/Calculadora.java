public class Calculadora {
    public int calcular(int a, int b, String operacion) throws OperacionNoValidaException{
        if(operacion==null){
            throw new OperacionNoValidaException("La operacion no puede ser nula");
        }
        return switch (operacion.toLowerCase()) {
            case "suma" -> a + b;
            case "resta" -> a - b;
            case "multiplicacion" -> a * b;
            case "division" -> a / b; //No dividir entre 0
            default -> throw new OperacionNoValidaException("Operación no válida. ");
        };
    }
}
