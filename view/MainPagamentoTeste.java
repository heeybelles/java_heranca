package br.edu.fatecpg.heranca.view;
import br.edu.fatecpg.heranca.model.PagamentoCartao;
import br.edu.fatecpg.heranca.model.PagamentoDinheiro;

public class MainPagamentoTeste {

	public static void main(String[] args) {
		 double valorCompra = 100.0;

	        PagamentoCartao cartao = new PagamentoCartao(valorCompra);
	        PagamentoDinheiro dinheiro = new PagamentoDinheiro(valorCompra);

	        System.out.println(cartao.emitirRecibo());
	        System.out.println();
	        System.out.println(dinheiro.emitirRecibo());

	}

}
