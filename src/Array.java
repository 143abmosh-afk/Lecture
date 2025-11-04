import java.util.Scanner;

public class Array {
    public static void main(String[] args) {
//        int[] arr = new int[5];
//        arr[0] = 5;
//        arr[1] = 1;
//        arr[2] = 2;
//        arr[3] = 3;
//
//        arr[4] = 4;
//        System.out.print(arr[0]);


        int[] arr = {9,2,3,43,2,1,4,};
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number you want to search:");
        int num = input.nextInt();
        int i = 0;
        boolean isfound = false;
        while (i< arr.length){
            if (arr[i] == num) {
                isfound =true;
            }

            i++;
        }

        if(isfound){
            System.out.println("The element found in the array");
        }else{
            System.out.println("The element is nof found in the array");
        }
    }
}
