//1. Write a program to create a basic calculator that can perform addition, subtraction, multiplication, and division. The program should ask for two numbers (floating point) and perform all the operations
// Hint => 
// Create a variable number1 and number 2 and take user inputs.
// Perform Arithmetic Operations of addition, subtraction, multiplication and division and assign the result to a variable and finally print the result
// I/P => number1, number2
// O/P => The addition, subtraction, multiplication and division value of 2 numbers ___ and ___ is ___, ____, ____, and ___

import java.util.Scanner;

class Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter 1st number: ");
        float variable1 = input.nextFloat();

        System.out.print("Enter 2nd number: ");
        float variable2 = input.nextFloat();

        float addition = variable1 + variable2;
        float subtraction = variable1 - variable2;
        float multiplication = variable1 * variable2;
        float division = variable1 / variable2;
        
        System.out.println("The addition, subtraction, multiplication and division value of 2 numbers " + variable1
                + " and " + variable2 + " is ");
        System.out.println(addition);
        System.out.println(subtraction);
        System.out.println(multiplication);
        System.out.println(division);
        input.close();
    }
}
