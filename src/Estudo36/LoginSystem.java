package Estudo36;

public class LoginSystem {
        Cliente cliente;

        LoginSystem(Cliente cliente) {
            this.cliente = cliente;
        }

        public String ValidarLogin(String tentantiva) {
            if(cliente.getLogin().equalsIgnoreCase(tentantiva)) {
                return ("Login Realizado");
            } else {
                return ("Login incorreto");
            }
        }
}
