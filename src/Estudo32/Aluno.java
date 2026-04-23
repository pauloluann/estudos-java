package Estudo32;

public class Aluno {
    String nomeCompleto;
    double nota1;
    double nota2;
    double nota3;
    int frequencia;

    Aluno(String nomeCompleto, double nota1, double nota2, double nota3, int frequencia) {
        this.nomeCompleto = nomeCompleto;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
        this.frequencia = frequencia;

    }

    public String getPrimeiroNome() {
        String[] primeiroNome = nomeCompleto.split(" ");
        return primeiroNome[0];

    }

    public String getPrimeiroNomeMaiusculo() {
        return getPrimeiroNome().toUpperCase();
    }

    public double calcularMedia() {
        return (nota1 + nota2 + nota3) / 3;

    }

    public String sitaçaoMedia() {
        double media = calcularMedia();
        if (media >= 7) {
            return ("APROVADO");
        } else if (media >= 5) {
            return ("RECUPERAÇAO");
        } else {
            return ("REPROVADO");
        }
    }

    public String getverificarFrequencia() {
         if (frequencia >= 75) {
            return ("BOA RELAÇAO DE FALTA");
         } else {
            return ("REPROVADO POR FALTAS");
         }

        }

    }

