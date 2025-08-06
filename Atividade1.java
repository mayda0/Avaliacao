import java.util.Scanner;
public class Atividade1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("digite a 1 nota");
        double nota1 = scanner.nextDouble();
        System.out.println("digite a 2 nota");
        double nota2 = scanner.nextDouble();
        System.out.println("digite a 3 nota");
        double nota3 = scanner.nextDouble();
        System.out.println("digite a 4 nota");
        double nota4 = scanner.nextDouble();
        System.out.println("digite a 5 nota");
        double nota5 = scanner.nextDouble();
        System.out.println("digite a 6 nota");
        double nota6 = scanner.nextDouble();
        System.out.println("digite a 7 nota");
        double nota7 = scanner.nextDouble();
        System.out.println("digite a 8 nota");
        double nota8 = scanner.nextDouble();
        double Bimestre1 = (nota1 + nota2) / 2;
        double Bimestre2 = (nota3 + nota4) / 2;
        double Bimestre3 = (nota5 + nota6) / 2;
        double Bimestre4 = (nota7 + nota8) / 2;
        double Semestre1 = (Bimestre1 + Bimestre2) / 2;
        double Semestre2 = (Bimestre3 + Bimestre4) / 2;
        double MediaFinal = (Semestre1 + Semestre2) / 2;
        System.out.println("1Bimestre:" + Bimestre1);
        System.out.println("2Bimestre:" + Bimestre2);
        System.out.println("1Semestre:" + Semestre1);
        System.out.println("-------------------");
        System.out.println("3Bimestre:" + Bimestre3);
        System.out.println("4Bimestre:" + Bimestre4);
        System.out.println("2Semestre:" + Semestre2);
        System.out.println("-------------------");
        System.out.println("MediaFinal:" + MediaFinal);
    }
}