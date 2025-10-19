package br.edu.fatecpg.heranca.view;
import br.edu.fatecpg.heranca.model.Calculadora;

public class MainCalculadora {

	public static void main(String[] args) {
		Calculadora calc = new Calculadora(10, 5);
        System.out.println("Resultado da soma: " + calc.soma());
        System.out.println("Resultado da subtração: " + calc.subtracao());
        System.out.println("Resultado da multiplicação: " + calc.multiplicacao());
        System.out.println("Resultado da divisão: " + calc.divisao());

	}

}
