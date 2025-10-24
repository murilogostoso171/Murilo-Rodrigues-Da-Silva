import java.util.Scanner;

public class Atividade1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] notas = new double[8];

        System.out.println("=== Sistema Escolar - Cálculo de Médias ===");

        // Entrada das 8 notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a " + (i + 1) + "ª nota: ");
            notas[i] = input.nextDouble();
        }

        // Cálculos das médias bimestrais
        double media1Bim = notas[0];
        double media2Bim = notas[1];
        double media3Bim = notas[2];
        double media4Bim = notas[3];
        double media5Bim = notas[4];
        double media6Bim = notas[5];
        double media7Bim = notas[6];
        double media8Bim = notas[7];

        // Cálculos das médias semestrais
        double semestre1 = (media1Bim + media2Bim) / 2;
        double semestre2 = (media3Bim + media4Bim) / 2;
        double semestre3 = (media5Bim + media6Bim) / 2;
        double semestre4 = (media7Bim + media8Bim) / 2;

        // Média final (média dos 4 semestres)
        double mediaFinal = (semestre1 + semestre2 + semestre3 + semestre4) / 4;

        // Exibição dos resultados
        System.out.println("\n=== Resultado Final ===");
        System.out.printf("1º Bimestre: %.1f%n", media1Bim);
        System.out.printf("2º Bimestre: %.1f%n", media2Bim);
        System.out.printf("1º Semestre: %.1f%n", semestre1);
        System.out.println("----------------------");
        System.out.printf("3º Bimestre: %.1f%n", media3Bim);
        System.out.printf("4º Bimestre: %.1f%n", media4Bim);
        System.out.printf("2º Semestre: %.1f%n", semestre2);
        System.out.println("----------------------");
        System.out.printf("5º Bimestre: %.1f%n", media5Bim);
        System.out.printf("6º Bimestre: %.1f%n", media6Bim);
        System.out.printf("3º Semestre: %.1f%n", semestre3);
        System.out.println("----------------------");
        System.out.printf("7º Bimestre: %.1f%n", media7Bim);
        System.out.printf("8º Bimestre: %.1f%n", media8Bim);
        System.out.printf("4º Semestre: %.1f%n", semestre4);
        System.out.println("----------------------");
        System.out.printf("Média Final: %.1f%n", mediaFinal);

        input.close();
    }
}
