package Exercicios;

import java.util.Scanner;

public class For {
    public static void main(String[] args) {

//        5. Use um for para exibir números de 1 a 10

//        for (int n = 0; n <= 10; n++){
//            System.out.println(n);
//        }




//        6. Peça um número e imprima a tabuada de 1 a 10
//        com for

        Scanner num = new Scanner(System.in);

        System.out.println("Digite um numero: ");

        int n1 = num.nextInt();

        for (int n2 = 1; n2 <= 10; n2++) {
            System.out.println(n1 + " X " + n2 + " = " + (n1 * n2));
        }


    }
}
