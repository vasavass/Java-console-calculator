import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean exit = true;
        while (exit) {
            System.out.println("Enter 1st number: ");
            double num1 = sc.nextDouble();
            System.out.println("Enter 2nd number: ");
            double num2 = sc.nextDouble();
            System.out.println("Enter operation(+ - * /): ");
            String operation = sc.next();
            switch (operation) {
                case "+":
                    System.out.println("Result: " + (num1 + num2));
                    break;
                case "-":
                    System.out.println("Result: " + (num1 - num2));
                    break;
                case "*":

                    System.out.println("Result: " + (num1 * num2));
                    break;
                case "/":
                    if (num2 != 0) {
                        System.out.println("Result: " + (num1 / num2));
                    } else {
                        System.out.println("Division by zero is impossible!");
                    }
                    break;
                default:
                    System.out.println("Unknown operation!");
            }
            System.out.println("Are you done with calculation?(y/n) : ");
            String answer = sc.next();
            switch (answer) {
                case "y":
                    exit = false;
                    break;
                    case "n":

                        break;
            }




        }
        sc.close();
    }

}




