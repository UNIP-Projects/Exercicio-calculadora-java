package com.example.calculadora;

import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;

/**
 * ConsoleUI
 *
 * Responsavel pela interacao via CLI: menu, leitura de entradas e exibicao de resultados.
 * Usa apenas ASCII nos textos para evitar problemas de encoding em terminais Windows.
 */
public class ConsoleUI implements AutoCloseable {

    private final Scanner scanner;
    private Double lastA = null;
    private Double lastB = null;
    private Double lastResult = null;

    public ConsoleUI() {
        this.scanner = new Scanner(System.in);
        this.scanner.useLocale(Locale.getDefault());
    }

    /** Exibe o menu principal. */
    public void showMenu() {
        System.out.println("=== Calculadora CLI ===");
        System.out.println("1) Adicao");
        System.out.println("2) Subtracao");
        System.out.println("3) Multiplicacao");
        System.out.println("4) Divisao");
        System.out.println("5) Limpar valores");
        System.out.println("0) Sair");
        System.out.print("Selecione uma opcao: ");
    }

    /** Le opcao do menu, retornando -1 se invalida. */
    public int readOption() {
        String input = Objects.toString(scanner.nextLine(), "").trim();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /** Le um double do console, aceitando virgula ou ponto. */
    public double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = Objects.toString(scanner.nextLine(), "").trim();
            if (line.isEmpty()) {
                System.out.println("Entrada vazia. Tente novamente.");
                continue;
            }
            String normalized = line.replace(',', '.');
            try {
                double value = Double.parseDouble(normalized);
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Valor invalido. Digite um numero (ex.: 12.34 ou 12,34).");
            }
        }
    }

    /** Exibe resultado com 2 casas decimais e guarda ultimo resultado. */
    public void showResult(double result) {
        String fmt = String.format(Locale.US, "%.2f", result);
        System.out.println("Resultado: " + fmt);
        this.lastResult = result;
    }

    /** Guarda ultimos operandos para possivel limpeza. */
    public void rememberOperands(double a, double b) {
        this.lastA = a;
        this.lastB = b;
    }

    /** Limpa operandos e resultado. */
    public void clearValues() {
        this.lastA = null;
        this.lastB = null;
        this.lastResult = null;
        System.out.println("Valores limpos.");
    }

    @Override
    public void close() {
        scanner.close();
    }
}