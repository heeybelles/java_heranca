package br.edu.fatecpg.heranca.model;

public class Calculadora implements IOperacaoMatematica {
    private double a, b;

    public Calculadora(double a, double b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public double soma() {
        return a + b;
    }

    @Override
    public double subtracao() {
        return a - b;
    }

    @Override
    public double multiplicacao() {
        return a * b;
    }

    @Override
    public double divisao() {
        if (b == 0) {
            System.out.println("Erro: divisão por zero!");
            return 0; 
        }
        return a / b;
    }
}
