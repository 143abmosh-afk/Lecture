import java.util.Scanner;

public class MaxMin {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Enter the number of element: ");
        int row = input.nextInt();
        int[] arr = new int[row];

        int i = 0;
        while (i< arr.length){
            System.out.print("Please enter the " + i +"th" + "element :");
            arr[i] = input.nextInt();

        }

    }
}
