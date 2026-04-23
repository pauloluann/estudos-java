package Estudo24;

public class Main {
    public static void main(String[] args) {

        Participante p1 = new Participante("Paulo Luan Oliveira Cavalcanti", "Estudando na Faculdade", 15);
        Participante p2 = new Participante("Gisele Ferrrei Rolim", "Estudando na Escola",17);
        EventosIngresso Ingresso1 = new EventosIngresso(p1, 5, "VIP");
        EventosIngresso ingresso2 = new EventosIngresso(p2, 2, "PADRAO");

        System.out.println("========== RESUMO ==========");
        Ingresso1.exibirResumo();
        System.out.println("============================");
        ingresso2.exibirResumo();
        System.out.println("============================");
    }

}