# Calculadora CLI em Java

Aplicação de linha de comando para operações aritméticas básicas (adição, subtração, multiplicação e divisão) com validação de entrada, tratamento de divisão por zero e resultados formatados com 2 casas decimais.

## Funcionalidades
- Menu interativo: `Adicao`, `Subtracao`, `Multiplicacao`, `Divisao`, `Limpar valores`, `Sair`.
- Aceita números com vírgula ou ponto.
- Resultados com 2 casas decimais.
- Tratamento de divisão por zero com mensagem clara.
- Permite múltiplos cálculos e limpeza de valores na mesma execução.

## Requisitos
- JDK 17 ou superior instalado (testado com `17.0.16`).
- Ambiente Windows/PowerShell ou CMD (funciona também em outros sistemas com JDK).

## Estrutura do Projeto
```
calculadora java/
├── src/
│   └── com/
│       └── example/
│           └── calculadora/
│               ├── CalculadoraJava.java
│               ├── ConsoleUI.java
│               └── CalculatorService.java
├── bin/                 # Saída de compilação (.class)
└── run-calculadora.bat  # Atalho para compilar e executar
```

## Executar (rápido)
- Duplo clique em `run-calculadora.bat` na pasta do projeto.
- Ou via terminal (CMD ou PowerShell):
  - `javac -d bin src\com\example\calculadora\CalculatorService.java src\com\example\calculadora\ConsoleUI.java src\com\example\calculadora\CalculadoraJava.java`
  - `java -cp bin com.example.calculadora.CalculadoraJava`

## Empacotar em JAR (opcional)
1. Compile os fontes (ver comando acima).
2. Crie um `manifest.mf` com o conteúdo:
   ```
   Main-Class: com.example.calculadora.CalculadoraJava
   ```
   Observação: o arquivo deve terminar com quebra de linha.
3. Empacote:
   - `jar cfm calculadora-cli.jar manifest.mf -C bin .`
4. Execute:
   - `java -jar calculadora-cli.jar`

## Uso
Menu principal:
```
=== Calculadora CLI ===
1) Adicao
2) Subtracao
3) Multiplicacao
4) Divisao
5) Limpar valores
0) Sair
```
Exemplos:
- Somar: escolha `1`, informe `12.5` e `3` → `Resultado: 15.50`.
- Divisão por zero: `4`, `10`, `0` → `Erro: Divisao por zero nao permitida.`
- Limpar valores: `5`.
- Sair: `0`.

## Testes Automatizados (simples)
Você pode alimentar entradas pré-definidas para validar o comportamento:
- Crie `test-input.txt` com o conteúdo:
  ```
  1
  12.5
  3
  4
  10
  0
  2
  7
  5
  3
  2.5
  4
  5
  0
  ```
- PowerShell:
  - `Get-Content test-input.txt | java -cp bin com.example.calculadora.CalculadoraJava | Out-File -FilePath test-output.txt -Encoding UTF8`
- CMD:
  - `type test-input.txt | java -cp bin com.example.calculadora.CalculadoraJava > test-output.txt`
- Verifique `test-output.txt` para confirmar resultados e mensagens.

## Observações
- Os textos do menu estão em ASCII para compatibilidade com o console do Windows; isso evita problemas de acentuação.
- Se desejar acentuação correta, execute com UTF-8 e adapte os textos. Ex.: `chcp 65001` no CMD e `-Dfile.encoding=UTF-8` ao iniciar o Java.

## Solução de Problemas
- "javac não reconhecido": instale o JDK e/ou ajuste o `PATH`.
- Erro ao empacotar JAR: verifique se o `manifest.mf` termina com quebra de linha e que os `.class` estão em `bin`.
- Abrir JAR no editor mostra caracteres "PK...": JAR é binário (ZIP); use `jar tf calculadora-cli.jar` para listar conteúdo.

## Licença
Este projeto é um exemplo educacional. Adapte e publique conforme sua necessidade. (Adicione uma licença se for distribuir publicamente.)