package Estudo37;

public class SistemaAcesso {
    Usuario usuario;

    SistemaAcesso(Usuario usuario) {
        this.usuario = usuario;

    }
    public String ValidarSenha(String tentativa) {
        if(usuario.getSenha().equalsIgnoreCase(tentativa)) {
            return ("SENHA CORRETA");
        } else {
            return ("SENHA INCORRETA");
        }
    }
}
