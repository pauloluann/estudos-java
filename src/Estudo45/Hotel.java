package Estudo45;

public class Hotel {
    Reserva reserva;

    Hotel(Reserva reserva) {
        this.reserva = reserva;
    }
    public double calcularValorBase() {
        double precoDiaria = reserva.quarto.precoDiaria;
        int quantidadeDias = reserva.quantidadeDias;
        return precoDiaria * quantidadeDias;

    }
    public double calcularTaxaServico() {
        double valorBase = calcularValorBase();
        if(reserva.quarto.getTipo().equalsIgnoreCase("LUXO")) {
            return valorBase * 0.15;
        } else {
            return valorBase * 0.05;
        }
    }
    public double calcularDesconto() {
        double valorBase = calcularValorBase();
        if(reserva.cliente.getTipo().equalsIgnoreCase("VIP")) {
            return valorBase * 0.10;
        } else {
            return 0;
        }
    }
    public double calcularTotal() {
        return calcularValorBase() + calcularTaxaServico() - calcularDesconto();
    }
    public String verificarMensagem() {
        if(reserva.cliente.getTipo().equalsIgnoreCase("VIP") && reserva.quarto.getTipo().equalsIgnoreCase("LUXO")) {
            return ("Cliente premium com reserva premium");
        } else {
            return ("Reserva padrão");
        }
    }
    public void exibirResumo() {
        System.out.println("================== RESUMO DE HOSPEDAGEM HOTEL ===================");
        System.out.println("===================== INFORMAÇOES CLIENTE ===================");
        System.out.println("Cliente: " + reserva.cliente.getNomeCompleto());
        System.out.println("Primeiro nome: " + reserva.cliente.getPrimeiroNome());
        System.out.println("TIPO: " + reserva.cliente.getTipo());
        System.out.println("===================== INFORMAÇOES QUARTO ===================");
        System.out.println("Numero do quarto: " + reserva.quarto.getNumero());
        System.out.println("Tipo quarto: " + reserva.quarto.getTipo());
        System.out.println("Preço da diaria do quarto: " + reserva.quarto.getPrecoDiaria());
        System.out.println("===================== INFORMAÇOES TAXAS ===================");
        System.out.println("Valor Base: " + calcularValorBase());
        System.out.println("Taxa de serviço: " + calcularTaxaServico());
        System.out.println("Desconto: " + calcularDesconto());
        System.out.println("Valor total: " + calcularTotal());
    }
}
