package br.gov.estudos.simulador_lancador_balistico;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Locale;
import java.util.Scanner;

@SpringBootApplication
public class SimuladorLancadorBalisticoApplication {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        String codigoTeste;
        double alturaPlataforma;
        double velocidadeInicial;
        double gravidade = 9.81;
        double massa = 2.0;

        codigoTeste = sc.next();
        alturaPlataforma = sc.nextDouble();
        velocidadeInicial = sc.nextDouble();

        double tempoQueda = Math.sqrt((2.0 * alturaPlataforma) / (gravidade));
        double alcanceHorizontal =  velocidadeInicial * tempoQueda;
        double energiaCineticaInicial = (massa * Math.pow(velocidadeInicial, 2.0)) / 2.0;

        System.out.printf("Relatório Balistico [%s]%n", codigoTeste);
        System.out.printf("Tempo de queda: %.2f s%n", tempoQueda);
        System.out.printf("Alcance horizontal: %.2f m%n", alcanceHorizontal);
        System.out.printf("Energia cinética inicial: %.2f J%n", energiaCineticaInicial);

        sc.close();
    }

}
