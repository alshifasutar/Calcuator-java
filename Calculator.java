import java.util.Scanner;
public class Calculator {
    public static void main(String[]args){
        Scanner s= new Scanner(System.in);
        int num1= s.nextInt();
        System.out.println("Enter the first number: "+num1);
        int num2= s.nextInt();
        System.out.println("Enter the second number: "+num2);
        System.out.println("Enter any one operator from +, - , *, /");
        char OP= s.next().charAt(0);
        int result;
        switch (OP){
            case '+':
                result= num1+num2;
                System.out.println("The addition of two numbers is : "+result);
                break;
            case  '-':
                result= num1-num2;
                System.out.println("The difference between two numbers is: "+result);
                break;
            case '*':
                result= num1*num2;
                System.out.println("The product of two numbers is: "+result);
                break;
            case '/':
                result= num1/num2;
                System.out.println("The division of two numbers is: "+result);
                break;
        }
s.close();
    }
}
