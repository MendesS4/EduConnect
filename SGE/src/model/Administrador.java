package model;

public class Administrador extends Usuario {
    private String nivelAcesso;

    public Administrador(String nome, String login, String senha, String nivelAcesso) {
        super(nome, login, senha);
        this.nivelAcesso = nivelAcesso;
    }

    public String getNivelAcesso() {
        return nivelAcesso;
    }

    @Override
    public String gerarRelatorio() {
        return String.format("Relatório Administrador: %s | Nível de Acesso: %s", getNome(), nivelAcesso);
    }
}
