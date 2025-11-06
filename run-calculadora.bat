@echo off
setlocal
cd /d "%~dp0"
if not exist bin mkdir bin
echo Compilando...
javac -d bin src\com\example\calculadora\CalculatorService.java src\com\example\calculadora\ConsoleUI.java src\com\example\calculadora\CalculadoraJava.java
if errorlevel 1 (
  echo Falha na compilacao.
  pause
  exit /b 1
)
echo Iniciando calculadora...
java -cp bin com.example.calculadora.CalculadoraJava
endlocal
