package model;

public abstract class Usuario implements Autenticacao {
    private String nome;
    private String login;
    private String senha;

    public Usuario(String nome, String login, String senha) {
        this.nome = nome;
        this.login = login;
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public String getLogin() {
        return login;
    }

    protected String getSenha() {
        return senha;
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return this.login != null && this.senha != null &&
                this.login.equals(login) && this.senha.equals(senha);
    }

    public abstract String gerarRelatorio();
}
