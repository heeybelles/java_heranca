package br.edu.fatecpg.heranca.model;

public class SistemaDeSeguranca {
    private String nome = "admin";
    private String senha = "1234";

    public SistemaDeSeguranca() {
    }

    public boolean verificar(String nome, String senha) {
        return this.nome.equals(nome) && this.senha.equals(senha);
    }

    public void logout() {
        this.nome = "";
        this.senha = "";
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
