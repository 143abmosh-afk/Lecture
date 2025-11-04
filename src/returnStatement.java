import java.util.Scanner;

public class returnStatement {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        greeting();
        multiplicationTable();

    }

    public static void multiplicationTable(){
        System.out.print("Enter the number you want to print multiplication table:");
        int a = input.nextInt();
        int i = 1;
        while (i<=10){
            System.out.println(a+"X"+i+"="+(a*i));
            i++;
        }
    }
    public static void greeting(){
        System.out.println("Welcome to multiplication calculator");

    }

}
