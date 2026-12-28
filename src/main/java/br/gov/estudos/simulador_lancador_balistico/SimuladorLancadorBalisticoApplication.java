package br.gov.estudos.simulador_lancador_balistico;

import java.util.Locale;
import java.util.Scanner;

public class SimuladorLancadorBalisticoApplication {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        final double GRAVIDADE = 9.81;
        final double MASSA = 2.0;
        
        String codigoTeste = sc.next();
        double alturaPlataforma = sc.nextDouble();
        double velocidadeInicial = sc.nextDouble();

        double tempoQueda = Math.sqrt((2.0 * alturaPlataforma) / (GRAVIDADE));
        double alcanceHorizontal =  velocidadeInicial * tempoQueda;
        double energiaCineticaInicial = (MASSA * Math.pow(velocidadeInicial, 2.0)) / 2.0;

        System.out.printf("Relatório Balístico [%s]%n", codigoTeste);
        System.out.printf("Tempo de queda: %.2f s%n", tempoQueda);
        System.out.printf("Alcance horizontal: %.2f m%n", alcanceHorizontal);
        System.out.printf("Energia cinética inicial: %.2f J%n", energiaCineticaInicial);

        sc.close();
    }

}
