package service;

import model.Usuario;

public class AutenticadorService {
    public boolean login(Usuario usuario, String login, String senha) {
        return usuario != null && usuario.autenticar(login, senha);
    }
}
