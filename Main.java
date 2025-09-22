import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Problem 1 - Greater number
        System.out.println("Please enter 1st number");
        int num1 = input.nextInt();
        System.out.println("Please enter 2nd number");
        int num2 = input.nextInt();
        if(num1 == num2){
            System.out.println("Both numbers are equal");
        }
        else if(num1 > num2){
            System.out.println("1st number is greater than 2nd number");
        }
        else{
            System.out.println("2nd number is greater than 1st number");
        }

        // Problem 2 - Check positivity
        System.out.println("Please enter a Number to check if it's +ve or -ve or Zero");
        int num3 = input.nextInt();
        if(num3 == 0){
            System.out.println("Number is zero");
        }
        else if(num3 < 0){
            System.out.println("Number is negative");
        }
        else{
            System.out.println("Number is positive");
        }

        // Problem 3 - Simple Calculator
        System.out.println("For simple calculation, please enter 1st number");
        int num4 = input.nextInt();
        System.out.println("Please enter 2nd number");
        int num5 = input.nextInt();
        System.out.println("please enter - or +");
        String operator1 = input.next();
        if(operator1.equals("+")){
            System.out.println(num4+num5);
        }
        else if(operator1.equals("-")){
            System.out.println(num4-num5);
        }
        else{
            System.out.println("Invalid operation");
        }

        input.close(); 
    }
}
