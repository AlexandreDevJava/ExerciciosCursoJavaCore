package Exercicios;

import java.util.Scanner;
import javax.swing.JOptionPane;

public class OperadoresLogicos {
    public static void main(String[] args) {
//        4. Crie um programa que realiza soma, subtração,
//        multiplicação e divisão entre dois números.


        Scanner numeros = new Scanner(System.in);

        double n1 = Integer.parseInt(JOptionPane.showInputDialog("Digite primeiro numero: "));
        double n2 = Integer.parseInt(JOptionPane.showInputDialog("Digite segundo numero: "));


        JOptionPane.showMessageDialog(null,
                "Soma: " + (n1 + n2) + "\n" + "Subtração: " + (n1 - n2)
                        + "\n" + "Multiplicação: " + (n1 * n2) + "\n" + "divisão: " + (n1 / n2));


    }
}
