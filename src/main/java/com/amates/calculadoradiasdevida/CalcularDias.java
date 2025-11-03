package com.amates.calculadoradiasdevida;

import java.util.ArrayList;
import java.util.Scanner;

public class CalcularDias {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> peoplesNames = new ArrayList<>();
        ArrayList<Integer> daysOfLife = new ArrayList<>();

        dataInput(scanner, peoplesNames, daysOfLife);

        scanner.close();
    }

    public static void dataInput(Scanner scanner, ArrayList<String> peoplesNames, ArrayList<Integer> daysOfLife) {

        while (true) {
            System.out.println("Insira o nome: ");
            peoplesNames.add(scanner.next());
            System.out.println("Insira a idade em anos: ");
            daysOfLife.add(scanner.nextInt() * 365);

            System.out.printf("%n%nDeseja inserir mais uma pessoa? %nS / N: ");

            if (scanner.next().equalsIgnoreCase("N")) break;
        }

        calculator(peoplesNames, daysOfLife);
    }

    public static void calculator(ArrayList<String> peoplesNames, ArrayList<Integer> daysOfLife) {
        int peopleAmount = peoplesNames.size();
        double daysAverage = 0;

        for (int n = 0; n < peopleAmount; n++) {
            daysAverage += daysOfLife.get(n);
        }

        daysAverage = daysAverage / peopleAmount;
        showResults(peopleAmount, daysAverage);
    }

    public static void showResults(int peopleAmount, double daysAverage) {
        System.out.println("Foram inseridas " + peopleAmount + " pessoas.");
        System.out.printf("A média de vida dessas pessoas é de %.0f dias %n", daysAverage);
    }

}
