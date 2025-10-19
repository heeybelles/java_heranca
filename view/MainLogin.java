package br.edu.fatecpg.heranca.view;

import br.edu.fatecpg.heranca.model.SistemaDeSeguranca;
import java.util.Scanner;

public class MainLogin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SistemaDeSeguranca sistema = new SistemaDeSeguranca();
        boolean autenticado = false;

        do {
            System.out.print("Digite o login: ");
            String login = sc.nextLine();

            System.out.print("Digite a senha: ");
            String senha = sc.nextLine();

            if (sistema.verificar(login, senha)) {
                autenticado = true;
                System.out.println("Login realizado com sucesso!");
            } else {
                System.out.println("Usuário ou senha inválidos. Tente novamente!\n");
            }
        } while (!autenticado);

        System.out.println("Bem-vindo, " + sistema.getNome());
        
        
        boolean respostaValida = false;
        while (!respostaValida) {
            System.out.println("Deseja sair da sua conta? Sim(S) ou Não(N)");
            String resposta = sc.nextLine();

            if (resposta.equalsIgnoreCase("S")) {
                sistema.logout();
                System.out.println("Você foi deslogado.\n");
                autenticado = false;
                respostaValida = true;
            } else if (resposta.equalsIgnoreCase("N")) {
                System.out.println("Você continua logado.\n");
                respostaValida = true;
            } else {
                System.out.println("Resposta inválida! Digite Sim(S) ou Não(N).\n");
            }
        }
    }
}
