import java.util.Scanner;

public class factorial {
    static Scanner input =  new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println( Factorial());

    }
    public static int Factorial(){
        System.out.print("Enter the number:");
        int num = input.nextInt();
        if(num==0) return 1;
        if(num ==1) return 1;
        if(num == 2) return 2;


        int fact = 1;
        int i = 1;
        while (i<=num){
             fact =fact*i;

            i++;

        }

        return fact;
    }
}
