23.	Calculadora y OperacionNoValidaException 

Crea la excepción OperacionNoValidaException, comprobada (hereda de Exception), y la clase Calculadora con el método int calcular(int a, int b, String operacion) throws OperacionNoValidaException. 

•	Las operaciones permitidas son suma, resta, multiplicacion y division. 

•	Cualquier otra operación lanza OperacionNoValidaException. 

•	Dividir entre cero produce ArithmeticException. 

Clase de prueba: TestCalculadora. Prueba al menos una operación de cada tipo, una operación inexistente y una división entre cero. Anota en comentarios las respuestas a estas preguntas: 

•	¿Por qué OperacionNoValidaException hereda de Exception y no de RuntimeException? 

•	¿Por qué el compilador obliga a capturarla o declararla? 

•	¿Por qué no hace falta declarar ArithmeticException con throws? 

•	¿Qué diferencia hay entre throw y throws? 
