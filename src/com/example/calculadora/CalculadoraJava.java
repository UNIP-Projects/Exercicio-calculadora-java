package com.example.calculadora;

import java.util.Locale;

/**
 * CalculadoraJava
 *
 * Classe principal que coordena a UI de console e o servico de calculo.
 * Atende aos requisitos: CLI intuitiva, operacoes basicas, validacao de entradas,
 * tratamento de divisao por zero, resultados com 2 casas e multiplos calculos
 * no mesmo programa, com opcao de limpar.
 */
public class CalculadoraJava {

    public static void main(String[] args) {
        CalculatorService service = new CalculatorService();
        try (ConsoleUI ui = new ConsoleUI()) {
            boolean continuar = true;
            while (continuar) {
                ui.showMenu();
                int opcao = ui.readOption();
                switch (opcao) {
                    case 1: // Adicao
                    case 2: // Subtracao
                    case 3: // Multiplicacao
                    case 4: // Divisao
                        double a = ui.readDouble("Informe o primeiro numero: ");
                        double b = ui.readDouble("Informe o segundo numero: ");
                        ui.rememberOperands(a, b);
                        try {
                            double resultado;
                            switch (opcao) {
                                case 1: resultado = service.add(a, b); break;
                                case 2: resultado = service.subtract(a, b); break;
                                case 3: resultado = service.multiply(a, b); break;
                                case 4: resultado = service.divide(a, b); break;
                                default: throw new IllegalStateException("Operacao desconhecida");
                            }
                            // Exibir com 2 casas (Locale.US garante ponto decimal)
                            System.out.println("Resultado: " + String.format(Locale.US, "%.2f", resultado));
                        } catch (IllegalArgumentException ex) {
                            System.out.println("Erro: " + ex.getMessage());
                        }
                        System.out.println();
                        break;
                    case 5:
                        ui.clearValues();
                        System.out.println();
                        break;
                    case 0:
                        continuar = false;
                        System.out.println("Saindo... Obrigado!");
                        break;
                    default:
                        System.out.println("Opcao invalida. Tente novamente.\n");
                        break;
                }
            }
        }
    }
}