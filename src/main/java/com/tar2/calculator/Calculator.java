package com.tar2.calculator;

/**
 * Clase Calculator para operaciones matemáticas básicas.
 * Incluye métodos para suma, resta, multiplicación, división y factorial.
 */
public class Calculator {
    
    /**
     * Suma dos números enteros.
     * @param a Primer número
     * @param b Segundo número
     * @return Resultado de la suma
     */
    public int add(int a, int b) {
        return a + b;
    }
    
    /**
     * Resta dos números enteros.
     * @param a Minuendo
     * @param b Sustraendo
     * @return Resultado de la resta
     */
    public int subtract(int a, int b) {
        return a - b;
    }
    
    /**
     * Multiplica dos números enteros.
     * @param a Primer factor
     * @param b Segundo factor
     * @return Resultado de la multiplicación
     */
    public int multiply(int a, int b) {
        return a * b;
    }
    
    /**
     * Divide dos números enteros.
     * @param a Dividendo
     * @param b Divisor
     * @return Resultado de la división como double
     * @throws IllegalArgumentException si el divisor es cero
     */
    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisor cannot be zero");
        }
        return (double) a / b;
    }
    
    /**
     * Calcula el factorial de un número.
     * @param n Número para calcular factorial
     * @return Factorial de n
     * @throws IllegalArgumentException si n es negativo
     */
    public int factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Number must be non-negative");
        }
        if (n == 0 || n == 1) {
            return 1;
        }
        
        int result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
    
    /**
     * Calcula la potencia de un número.
     * @param base Base
     * @param exponent Exponente
     * @return Resultado de la potencia
     */
    public double power(double base, int exponent) {
        if (exponent == 0) {
            return 1;
        }
        
        double result = 1;
        int absExponent = Math.abs(exponent);
        
        for (int i = 0; i < absExponent; i++) {
            result *= base;
        }
        
        return exponent > 0 ? result : 1 / result;
    }
    
    /**
     * Calcula el módulo (resto) de la división entre dos números.
     * Usa el operador % de Java que puede devolver valores negativos
     * para números negativos.
     * @param a Dividendo
     * @param b Divisor
     * @return Resultado del módulo (resto de la división)
     * @throws IllegalArgumentException si el divisor es cero
     */
    public int modulo(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisor cannot be zero");
        }
        return a % b;
    }
    
    /**
     * Calcula el módulo matemático (siempre positivo).
     * Para números negativos, ajusta el resultado para que sea positivo.
     * @param a Dividendo
     * @param b Divisor
     * @return Módulo matemático (siempre entre 0 y |b|-1)
     * @throws IllegalArgumentException si el divisor es cero
     */
    public int mathematicalModulo(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisor cannot be zero");
        }
        int result = a % b;
        return result >= 0 ? result : result + Math.abs(b);
    }
    
    /**
     * Calcula la raíz cuadrada de un número.
     * @param n Número para calcular raíz cuadrada
     * @return Raíz cuadrada aproximada
     * @throws IllegalArgumentException si n es negativo
     */
    public double sqrt(double n) {
        if (n < 0) {
            throw new IllegalArgumentException("Cannot calculate square root of negative number");
        }
        if (n == 0) {
            return 0;
        }
        
        // Método de Newton para raíz cuadrada
        double x = n;
        double epsilon = 0.000001;
        
        while (Math.abs(x * x - n) > epsilon) {
            x = (x + n / x) / 2;
        }
        
        return x;
    }
}