public class TestCalculadora {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        // Operaciones válidas
        try {
            System.out.println("Suma (10 + 5): " + calc.calcular(10, 5, "suma"));
            System.out.println("Resta (10 - 5): " + calc.calcular(10, 5, "resta"));
            System.out.println("Multiplicación (10 * 5): " + calc.calcular(10, 5, "multiplicacion"));
            System.out.println("División (10 / 5): " + calc.calcular(10, 5, "division"));
        } catch (OperacionNoValidaException e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }

        // OperacionNoValidaException
        try {
            System.out.println(calc.calcular(10, 5, "potencia"));
        } catch (OperacionNoValidaException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // División entre cero
        try {
            System.out.println(calc.calcular(10, 0, "division"));
        } catch (ArithmeticException | OperacionNoValidaException e) {
            System.out.println("Error: " + e.getMessage());
        }

        /*
         ¿Por qué OperacionNoValidaException hereda de Exception y no de RuntimeException?
         Porque es una condición de error previsible del dominio (pedir una operación no soportada) que el código que
         llama a calcular() debe contemplar y manejar de forma explícita.


         ¿Por qué el compilador obliga a capturarla o declararla?
         Porque las subclases de Exception que no heredan de RuntimeException son excepciones comprobadas
         (checked exceptions), y Java exige tratarlas con try-catch o propagarlas con throws para garantizar que no
         pasen desapercibidas.


         ¿Por qué no hace falta declarar ArithmeticException con throws?
         Porque ArithmeticException hereda de RuntimeException (excepción no comprobada / unchecked), reservada para
         errores de programación o condiciones de ejecución como dividir entre cero.


         ¿Qué diferencia hay entre throw y throws?
         - throw se usa dentro de un metodo o bloque para lanzar una instancia concreta de excepción.
         - throws se pone en la firma de un metodo para indicar qué excepciones comprobadas puede propagar hacia quien
         lo invoque.
         */
    }
}
