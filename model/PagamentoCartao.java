package br.edu.fatecpg.heranca.model;

public class PagamentoCartao implements IPagamento {
	private double valor;
	
	public PagamentoCartao(double vl) {
		this.valor=vl;
	}

	@Override
	public double calcularPagamento() {
		return valor*1.05;
	}

	@Override
	public String emitirRecibo() {
		return "Pagamento no cartão\nValor original: R$" + valor +
	               "\nValor com taxa: R$" + calcularPagamento();
		
	}
}
