import java.util.Scanner;

public class functionCall {
    static Scanner input = new Scanner(System.in);
        public static void main(String[] args) {
            firstPattern();
            thirdPattern();
            secondPattern();

        }
        public static void firstPattern(){
            System.out.print("Enter the number your want to print number of rows in the pattern:");
            int a = input.nextInt();
            int i = 0;
            while (i<a){
                System.out.print("*");
                int j = 0;
                while (j<i){
                    System.out.print(" *");
                    j++;
                }
                System.out.println();
                i++;
            }

        }
        public static void thirdPattern(){
            System.out.print("Enter the number you want to print rows:");
            int b = input.nextInt();
            int i = b;
            while (i>0){
                int j =0;
                while (j<i){
                    System.out.print(" *");
                    j++;
                }
                System.out.println();
                i--;
            }

        }
        public static void secondPattern(){
            System.out.print("Enter the number you want to print rows:");
            int c = input.nextInt();
            int i = 1;
            while (i<c){
                int j = i;
                while (j<c){
                    System.out.print("  ");
                    j++;
                }
                int k = 1;
                while (k<=i){
                    System.out.print("* ");
                    k++;
                }
                System.out.println();
                i++;
            }



        }
    }

