package com.example.calculadora;

/**
 * CalculatorService
 *
 * Responsavel pelas operacoes matematicas basicas. Mantem regras
 * de validacao (ex.: divisao por zero).
 */
public class CalculatorService {

    /** Soma dois numeros. */
    public double add(double a, double b) { return a + b; }

    /** Subtrai b de a. */
    public double subtract(double a, double b) { return a - b; }

    /** Multiplica dois numeros. */
    public double multiply(double a, double b) { return a * b; }

    /**
     * Divide a por b.
     * @throws IllegalArgumentException se b == 0.
     */
    public double divide(double a, double b) {
        if (b == 0.0) {
            throw new IllegalArgumentException("Divisao por zero nao permitida.");
        }
        return a / b;
    }
}