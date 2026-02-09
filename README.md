# Digital Billboard Grid (JavaBasics_Task_95_V0.1)

## 📖 Description
This project simulates a digital information board represented by a 3x2 grid. The objective is to place a specific message in the final panel (bottom-right corner) and verify its coordinates by rendering the entire grid structure to the console.

## 📋 Requirements Compliance
Task 95:
**Create a 3x2 String array, place "Hello" at [2][1], and visualize the table.**

**Requirements:**
- Declare `String[][] displayGrid = new String[3][2]`.
- Assign `"Hello"` to the last index: `displayGrid[2][1]`.
- Print the specific element to the console.
- Display the whole grid for visual verification of the "Hello" position.

## 🚀 Architectural Stack
- **Matrix Coordinate System**: Understanding that a $3 \times 2$ grid has rows $0, 1, 2$ and columns $0, 1$.
- **Nested Iteration**: Using loops within loops to traverse and display two-dimensional data.

## 🏗️ Implementation Details
- **The Corner Logic**: The "last" panel in a $M \times N$ grid is always found at index `[M-1][N-1]`.
- **Null Management**: Since the array is of type `String`, uninitialized cells contain `null`. The code handles this during visualization to keep the display clean.

## 📋 Expected result
```text
--- Billboard Visual Confirmation ---
[     ] [     ] 
[     ] [     ] 
[     ] [Hello] 

Target element [2][1]: Hello
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── DigitalBillboard.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

public class DigitalBillboard {
    public static void main(String[] args) {

        String[][] displayGrid = new String[3][2];
        displayGrid[2][1] = "Hello";

        System.out.println("--- Billboard Visual Confirmation ---");
        for (int row = 0; row < displayGrid.length; row++) {
            for (int col = 0; col < displayGrid[row].length; col++) {
                String cellValue = (displayGrid[row][col] == null) ? "[     ]" : "[" + displayGrid[row][col] + "]";
                System.out.print(cellValue + " ");
            }
            System.out.println();
        }
        System.out.println("\nTarget element [2][1]: " + displayGrid[2][1]);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
