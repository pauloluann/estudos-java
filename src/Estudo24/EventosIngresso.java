package Estudo24;

public class EventosIngresso {
    Participante participante;
    double quantidadeDias;
    String tipoingresso;

    EventosIngresso(Participante participante, double quantidadeDias, String tipoingresso) {
        this.participante = participante;
        this.quantidadeDias = quantidadeDias;
        this.tipoingresso = tipoingresso;
    }

    public double ValorBase() {
        if (tipoingresso.equalsIgnoreCase("Vip")) {
            return 120;
        } else if (tipoingresso.equalsIgnoreCase("padrao")) {
            return 80;
        } else if (tipoingresso.equalsIgnoreCase("Estudante")) {
            return 40;
        } else {
            System.out.println("INGRESSO INDISPONIVEL");
            return 0;

        }
    }
        public double Desconto() {
            if (participante.idade < 18&&tipoingresso.equalsIgnoreCase("vip")){
                return 30;
            } else if (participante.idade < 18) {
                return 15;
            } else {
                return 0;

            }
        }
        public double ValorFinal() {
            return ValorBase() - Desconto();

        }

        public void exibirResumo() {
            System.out.println("Nome completo: " + participante.getPrimeiroNome());
            System.out.println("Primeiro nome: " + participante.nomeCompleto);
            System.out.println("Tipoingresso: " + tipoingresso);
            System.out.println("Valor Base: " + ValorBase());
            System.out.println("Valor do Desconto: " + Desconto());
            System.out.println("Valor final do desconto: " + ValorFinal());

        }

    }


