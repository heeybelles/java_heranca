package br.edu.fatecpg.heranca.model;

public interface IAutenticavel {
    public String login(String login, String senha);
    public void logout();
}
