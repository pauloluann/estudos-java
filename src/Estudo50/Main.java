package Estudo50;

public class Main {
    public static void main(String[] args) {

        Cliente c1 = new Cliente("Paulo Luan Oliveira Cavalcanti", 22, "vip");
        Cliente c2 = new Cliente("Gisele Ferreira Rolim", 17, "vip");

        Filme f1 = new Filme("Batman: O Cavaleiro das Trevas Ressurge", "3D", 35.00);
        Filme f2 = new Filme("Barbie", "2D", 30);

        Ingresso i1 = new Ingresso(c1, f1, 2);
        Ingresso i2 = new Ingresso(c1, f2, 1);

        Ingresso i3 = new Ingresso(c2, f1, 2);
        Ingresso i4 = new Ingresso(c2, f2,3);

        Cliente clienteAtual = null;
        Ingresso[] ingressos = {i1, i2, i3, i4};

        for (int i = 0; i < ingressos.length; i++) {
            Cliente clienteDoIngresso = ingressos[i].getCliente();

            if (clienteAtual == null || !clienteAtual.equals(clienteDoIngresso)) {

                System.out.println("==================================================");
                System.out.println("CLIENTE: " + clienteDoIngresso.getPrimeiroNome().toUpperCase());
                System.out.println("TIPO: " + clienteDoIngresso.getTipo().toUpperCase());
                System.out.println("--------------------------------------------------");

                clienteAtual = clienteDoIngresso;
            }

            Cinema cinema = new Cinema(ingressos[i]);
            System.out.println((i + 1) + " - " + ingressos[i].getCliente().getPrimeiroNome() +" | Filme: " + ingressos[i].getFilme().getNome() + " - " + ingressos[i].getFilme().getTipo() + " | Qtd: " + ingressos[i].getQuantidade() + " | Total: " + cinema.calcularTotal());


            System.out.println("Subtotal: " + cinema.calcularSubtotal() + " TaxaExtra: " + cinema.calcularTaxaExtra() + " Desconto: " + cinema.calcularDesconto() + " Total: " + cinema.calcularTotal());

        }
        System.out.println("=========================================================================================");
        Cinema cinema = new Cinema(ingressos[0]);
        System.out.println("Mensagem final: " + cinema.mensagemFinal());
    }


}
