import java.util.Scanner;

public class kk {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        inputMarks();

    }
    public static void inputMarks(){
        System.out.print("Enter the number of student:");
        int num = input.nextInt();
        int i = 0;
        while (i<num){
            System.out.print("Enter the mask of "+i+"ith student:");
            int marks = input.nextInt();
            i++;
        }
    }
}
