import java.util.Scanner;

public class SumOdd {
    static Scanner input = new Scanner(System.in);

        public static void main(String[] args) {
            System.out.println(GetSum());

    }
    public static int GetSum(){
        System.out.print("Enter the number you want to sum upto:");
        int n = input.nextInt();
        int i = 1;

        int sum=0;
        while (i <= n) {
            if(i%2!=0){
                sum +=i;
            }
            i++;

        }

        return sum;
    }
}
