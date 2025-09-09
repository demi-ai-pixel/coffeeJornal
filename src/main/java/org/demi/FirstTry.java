package org.demi;

import java.util.Scanner;

public class FirstTry{
    public static void main(String[] args ){


        System.out.println("Willkommen zum Coffe-Journal!");
        System.out.println("=============================");

        Scanner sc= new Scanner(System.in);

        String[] kaffeeNamen = new String[10];
        int[] bewertung = new int[10];
        int anzahlKaffee = 0;

        while (true){
            System.out.println("==Menü==");
            System.out.println("1. Kaffe hinzufügen: ");
            System.out.println("2. Alle anzeigen");
            System.out.println("3. Beenden");
            System.out.print("Wähle: ");

            int wahl = sc.nextInt();
            sc.nextLine();

            if ( wahl == 3 ){
                break;
            }
            switch (wahl){
                case 1:
                    System.out.print("Geben Sie ihren Lieblingskaffe ein: ");
                    kaffeeNamen[anzahlKaffee] = sc.nextLine();


                    System.out.print("Wie wie Sterne hat dein Lieblingskaffe(1-10)? ");
                    bewertung[anzahlKaffee] = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Lieblingskaffe: " + kaffeeNamen[anzahlKaffee]);
                    System.out.println("Sterne: " + bewertung[anzahlKaffee]);

                    anzahlKaffee++;
                    break;

                case 2:
                    System.out.println("=== Deine Lieblingssorten Kaffee===");
                    for ( int i =0; i < anzahlKaffee; i++){
                        System.out.println((i+1) + ". " + kaffeeNamen[i] + "-" + bewertung[i] + "/10 Sterne");

                    }
                    break;
            }

        }
        sc.close();
    }
}