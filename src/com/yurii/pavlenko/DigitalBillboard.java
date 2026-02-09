package com.yurii.pavlenko;

/**
 * DigitalBillboard: Configures a 3x2 message grid.
 * Assigns a value to the bottom-right cell and visualizes
 * the entire grid for positioning verification.
 */
public class DigitalBillboard {
    public static void main(String[] args) {
        // Create a 3x2 String array
        String[][] displayGrid = new String[3][2];

        // Assign "Hello" to the 3rd row, 2nd column (index [2][1])
        displayGrid[2][1] = "Hello";

        // Visualize the entire grid to verify position
        System.out.println("--- Billboard Visual Confirmation ---");
        for (int row = 0; row < displayGrid.length; row++) {
            for (int col = 0; col < displayGrid[row].length; col++) {
                // If the cell is null, display [empty], otherwise show the value
                String cellValue = (displayGrid[row][col] == null) ? "[     ]" : "[" + displayGrid[row][col] + "]";
                System.out.print(cellValue + " ");
            }
            System.out.println(); // Move to the next line after each row
        }

        System.out.println("\nTarget element [2][1]: " + displayGrid[2][1]);
    }
}