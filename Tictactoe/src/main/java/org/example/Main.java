package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {  // Step 1: Create a 3x3 board using 2D array
        char[][] board = new char[3][3];

        // Step 2: Initialize the board with '-'
        for (int i = 0; i < 3; i++) {          // Outer loop for rows
            for (int j = 0; j < 3; j++) {      // Inner loop for columns
                board[i][j] = '-';
            }
        }

        // Step 3: Display the board
        System.out.println("Tic-Tac-Toe Board:\n");

        for (int i = 0; i < 3; i++) {          // Loop through rows
            for (int j = 0; j < 3; j++) {      // Loop through columns
                System.out.print(board[i][j] + " ");
            }
            System.out.println();              // Move to next line after each row
        }
    }
    }




