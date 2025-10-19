package br.edu.fatecpg.heranca.model;

public class PagamentoDinheiro implements IPagamento {
   private double valor;
	
	public PagamentoDinheiro(double vl) {
		this.valor=vl;
	}

	@Override
	public double calcularPagamento() {
		return valor*0.9;
	}

	@Override
	public String emitirRecibo() {
		return "Pagamento em dinheiro\nValor original: R$" + valor +
	               "\nValor com desconto: R$" + calcularPagamento();
		
	}
}
