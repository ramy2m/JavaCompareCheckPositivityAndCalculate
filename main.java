import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//Problem 1
    //greater number:
        System.out.println("Please enter 1st number");
        Scanner number1 = new Scanner(System.in);
        int num1 = number1.nextInt();
        System.out.println("Please enter 2nd number");
        Scanner number2 = new Scanner(System.in);
        int num2 = number2.nextInt();
        if(num1 == num2){
            System.out.println("Both numbers are equal");
        }
        else if(num1 > num2){
            System.out.println("1st number is greater than 2nd number");
        }
        else{
            System.out.println("2nd number is greater than 1st number");
        }

//Problem 2
        //Check positivity
        System.out.println("Please enter a Number to check if it's =ve or -ve or Zero");
        Scanner number3 = new Scanner(System.in);
        int num3 = number3.nextInt();
        if(num3 == 0){
            System.out.println("Number is zero");
        }
        else if(num3 < 0){
            System.out.println("Number is negative");
        }
        else{
            System.out.println("Number is positive");
        }

        //Problem 3
        //Simple Calculator
        System.out.println("For simple calculation, please enter 1st number");
        Scanner number4 = new Scanner(System.in);
        int num4 = number4.nextInt();
        System.out.println("Please enter 2nd number");
        Scanner number5 = new Scanner(System.in);
        int num5 = number5.nextInt();
        System.out.println("please enter - or +");
        Scanner operator = new Scanner(System.in);
        String operator1 = operator.nextLine();
        if(operator1.equals("+")){
            System.out.println(num4+num5);
        }
        else if(operator1.equals("-")){
            System.out.println(num4-num5);
        }
        else{
            System.out.println("Invalid operation");
        }


    }
}