package br.com.fiap.produtos;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero = sc.nextInt();

        while (numero != 10){
            System.out.println("Número Incorreto");
            numero = sc.nextInt();
        }

        System.out.println("Número Correto");

        sc.close();

    }
}