import java.util.Scanner;  // calculator app
public class Project1 {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the first number");
    int num1 = sc.nextInt();
    System.out.println("Enter the second number");
    int num2 = sc.nextInt();
    System.out.println("Enter the operation(+,-,*,/)");
    char operation = sc.next().charAt(0);
    long result = 0;
    boolean valid = true;
    switch (operation) {
        case '+':
            result = num1 + num2;
            break;
        case '-':
            result = num1 - num2;
            break;
        case '*':
            result = num1 * num2;
            break;
        case '/':
            if (num2 != 0) {
                result = num1 / num2;
            } else {
                System.out.println("error");
            }
            break;
        default:
            System.out.println("invalid operation");
            valid = false;
    }
    if (valid) {
        System.out.println("Result : " + result);
    }
  }
}



