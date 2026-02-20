package Exercicios;
import java.util.Scanner;

public class ScannerEConcatenação {
    public static void main(String[] args) {
//        3. use Scanner para receber um nome e exibir "Olá, [Nome]!".

        Scanner name = new Scanner(System.in);

        System.out.println("Qual o seu nome ?");

        String nome = name.nextLine();

        System.out.println("Olá " + nome + "!");




    }

}
