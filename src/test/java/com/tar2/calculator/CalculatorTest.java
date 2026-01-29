package com.tar2.calculator;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase Calculator.
 */
class CalculatorTest {
    
    private Calculator calculator;
    
    @BeforeEach
    void setUp() {
        calculator = new Calculator();
        System.out.println("Iniciando test...");
    }
    
    @AfterEach
    void tearDown() {
        System.out.println("Test completado.");
    }
    
    @Test
    @DisplayName("Suma: 5 + 3 = 8")
    void testAddPositiveNumbers() {
        // Arrange
        int a = 5;
        int b = 3;
        int expected = 8;
        
        // Act
        int result = calculator.add(a, b);
        
        // Assert
        assertEquals(expected, result, "5 + 3 debe ser 8");
    }
    
    @Test
    @DisplayName("Suma con números negativos")
    void testAddWithNegativeNumbers() {
        assertEquals(2, calculator.add(5, -3));
        assertEquals(-8, calculator.add(-5, -3));
        assertEquals(0, calculator.add(5, -5));
    }
    
    @ParameterizedTest(name = "Resta: {0} - {1} = {2}")
    @CsvSource({
        "10, 3, 7",
        "0, 0, 0",
        "-5, -3, -2",
        "5, 10, -5",
        "100, 50, 50"
    })
    void testSubtract(int a, int b, int expected) {
        assertEquals(expected, calculator.subtract(a, b),
            () -> a + " - " + b + " debe ser " + expected);
    }
    
    @Test
    @DisplayName("Multiplicación básica")
    void testMultiply() {
        assertEquals(15, calculator.multiply(5, 3));
        assertEquals(0, calculator.multiply(5, 0));
        assertEquals(-15, calculator.multiply(5, -3));
        assertEquals(15, calculator.multiply(-5, -3));
    }
    
    @Test
    @DisplayName("División exitosa")
    void testDivideSuccess() {
        assertEquals(2.5, calculator.divide(5, 2), 0.001);
        assertEquals(0.0, calculator.divide(0, 5), 0.001);
        assertEquals(-2.5, calculator.divide(-5, 2), 0.001);
        assertEquals(2.5, calculator.divide(-5, -2), 0.001);
    }
    
    @Test
    @DisplayName("División por cero - debe lanzar excepción")
    void testDivideByZero() {
        // Arrange & Act & Assert
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> calculator.divide(10, 0),
            "Debería lanzar IllegalArgumentException"
        );
        
        // Verificar mensaje de error
        assertEquals("Divisor cannot be zero", exception.getMessage());
    }
    
    @Test
    @DisplayName("Factorial de 0 y 1")
    void testFactorialBaseCases() {
        assertEquals(1, calculator.factorial(0));
        assertEquals(1, calculator.factorial(1));
    }
    
    @Test
    @DisplayName("Factorial de 5")
    void testFactorialFive() {
        assertEquals(120, calculator.factorial(5));
    }
    
    @ParameterizedTest(name = "Factorial de {0}")
    @ValueSource(ints = {2, 3, 4, 6, 7})
    void testFactorialParameterized(int n) {
        // Calcular factorial esperado
        int expected = 1;
        for (int i = 1; i <= n; i++) {
            expected *= i;
        }
        
        assertEquals(expected, calculator.factorial(n));
    }
    
    @Test
    @DisplayName("Factorial con número negativo - debe lanzar excepción")
    void testFactorialNegative() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> calculator.factorial(-5)
        );
        
        assertEquals("Number must be non-negative", exception.getMessage());
    }
    
    @Test
    @DisplayName("Potencia positiva")
    void testPowerPositiveExponent() {
        assertEquals(8.0, calculator.power(2.0, 3), 0.001);
        assertEquals(1.0, calculator.power(5.0, 0), 0.001);
        assertEquals(25.0, calculator.power(5.0, 2), 0.001);
        assertEquals(1.0, calculator.power(1.0, 100), 0.001);
    }
    
    @Test
    @DisplayName("Potencia negativa")
    void testPowerNegativeExponent() {
        assertEquals(0.125, calculator.power(2.0, -3), 0.001);
        assertEquals(0.04, calculator.power(5.0, -2), 0.001);
        assertEquals(1.0, calculator.power(1.0, -5), 0.001);
    }
    
    @Test
    @DisplayName("Módulo de números (comportamiento Java %)")
    void testModulo() {
        // En Java: -10 % 3 = -1 (no 2 como en matemáticas)
        assertEquals(1, calculator.modulo(10, 3));
        assertEquals(0, calculator.modulo(10, 5));
        assertEquals(-1, calculator.modulo(-10, 3)); // ¡Corregido!
        assertEquals(-1, calculator.modulo(-10, -3));
        assertEquals(1, calculator.modulo(10, -3));
    }
    
    @Test
    @DisplayName("Módulo matemático (siempre positivo)")
    void testMathematicalModulo() {
        assertEquals(1, calculator.mathematicalModulo(10, 3));
        assertEquals(0, calculator.mathematicalModulo(10, 5));
        assertEquals(2, calculator.mathematicalModulo(-10, 3)); // Matemáticamente correcto
        assertEquals(2, calculator.mathematicalModulo(-10, -3));
        assertEquals(1, calculator.mathematicalModulo(10, -3));
    }
    
    @Test
    @DisplayName("Módulo por cero - debe lanzar excepción")
    void testModuloByZero() {
        assertThrows(IllegalArgumentException.class,
            () -> calculator.modulo(10, 0));
        
        assertThrows(IllegalArgumentException.class,
            () -> calculator.mathematicalModulo(10, 0));
    }
    
    @Test
    @DisplayName("Raíz cuadrada de números positivos")
    void testSqrt() {
        assertEquals(2.0, calculator.sqrt(4.0), 0.001);
        assertEquals(3.0, calculator.sqrt(9.0), 0.001);
        assertEquals(0.0, calculator.sqrt(0.0), 0.001);
        assertEquals(1.0, calculator.sqrt(1.0), 0.001);
    }
    
    @Test
    @DisplayName("Raíz cuadrada de número negativo - debe lanzar excepción")
    void testSqrtNegative() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> calculator.sqrt(-4.0)
        );
        
        assertEquals("Cannot calculate square root of negative number", exception.getMessage());
    }
    
    @Test
    @DisplayName("Prueba de múltiples operaciones secuenciales")
    void testMultipleOperations() {
        // Arrange
        int a = 10;
        int b = 3;
        
        // Act
        int sum = calculator.add(a, b);        // 13
        int subtract = calculator.subtract(a, b); // 7
        int multiply = calculator.multiply(a, b); // 30
        double divide = calculator.divide(a, b);  // 3.333...
        int modulo = calculator.modulo(a, b);     // 1
        
        // Assert
        assertEquals(13, sum);
        assertEquals(7, subtract);
        assertEquals(30, multiply);
        assertEquals(3.333, divide, 0.001);
        assertEquals(1, modulo);
    }
    
    @Test
    @DisplayName("Prueba combinada: factorial de la suma")
    void testCombinedOperations() {
        // (5 + 3)! = 8! = 40320
        int sum = calculator.add(5, 3);
        int factorial = calculator.factorial(sum);
        
        assertEquals(40320, factorial);
    }
}