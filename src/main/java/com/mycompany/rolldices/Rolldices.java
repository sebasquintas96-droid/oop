/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.rolldices;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author Sebastian
 */
public class Rolldices {

    // Función para lanzar un dado
    public static int rollDices() {
        Random random = new Random();
        return random.nextInt(6) + 1;
    }

    public static void main(String[] args) {

        Scanner data = new Scanner(System.in);

        int lives = 5;
        int dice1, dice2;
        int suma;

        int totalLanzamientos = 0;
        int totalPares = 0;
        int totalImpares = 0;
        int totalIguales = 0;
        int igualesConsecutivos = 0;

        boolean game = true;

        String player_name;
        String key;

        System.out.println("::: WELCOME TO ROLL DICES :::");

        System.out.print("Your player name: ");
        player_name = data.nextLine();

        System.out.println("\nPress ENTER to start the game!");
        key = data.nextLine();

        while (game) {

            totalLanzamientos++;

            dice1 = rollDices();
            dice2 = rollDices();

            suma = dice1 + dice2;

            System.out.println("\n==============================");
            System.out.println("L" + totalLanzamientos);
            System.out.println("==============================");
            System.out.println("Player: " + player_name);
            System.out.println("Lives: " + lives);
            System.out.println("Dice 1: " + dice1);
            System.out.println("Dice 2: " + dice2);
            System.out.println("Sum: " + suma);

            // Si la suma es par
            if (suma % 2 == 0) {
                totalPares++;
                System.out.println("The sum is EVEN");
            } else {
                totalImpares++;
                lives--;
                System.out.println("The sum is ODD");
                System.out.println("You lose one life");
            }

            // Par de 6
            if (dice1 == 6 && dice2 == 6) {
                lives++;
                System.out.println("Double six! You gain one life");
            }

            // Dados iguales
            if (dice1 == dice2) {

                totalIguales++;
                igualesConsecutivos++;

                System.out.println("Equal dices");

                if (igualesConsecutivos == 3) {
                    System.out.println("\n***** YOU WIN *****");
                    game = false;
                }

            } else {
                igualesConsecutivos = 0;
            }

            System.out.println("Current lives: " + lives);

            // GAME OVER
            if (lives <= 0) {
                System.out.println("\n***** GAME OVER *****");
                game = false;
            }

            // Continuar jugando
            if (game) {
                System.out.println("\nPress ENTER to roll again...");
                data.nextLine();
            }
        }

        // Informe final
        System.out.println("\n==============================");
        System.out.println("FINAL REPORT");
        System.out.println("==============================");
        System.out.println("Total rolls: " + totalLanzamientos);
        System.out.println("Total even sums: " + totalPares);
        System.out.println("Total odd sums: " + totalImpares);
        System.out.println("Total equal dices: " + totalIguales);

        data.close();
    }
}
    
