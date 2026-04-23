package Estudo20;

public class Main {
    public static void main(String[] args) {

        Usuarios[] usuarios = new Usuarios[3];

        usuarios[0] = new Usuarios("Paulo", 17);
        usuarios[1] = new Usuarios("Luan", 30);
        usuarios[2] = new Usuarios("Oliveira", 40);

        for(int i = 0; i < usuarios.length; i++) {

            Usuarios usuario = usuarios[i];

            if(usuario.getIdade() >= 18) {
                System.out.println(usuario.getNome() + " - Acesso Permitido");
            } else {
                System.out.println(usuario.getNome() + " - Acesso Negado");
            }
        }


    }

}
