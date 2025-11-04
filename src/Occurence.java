import java.util.Scanner;

public class Occurence {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {

        System.out.print("Enter the number of element in the array: ");
        int num = input.nextInt();
        int [] arr = new int[num];

        int i = 0;
        while (i<num){
            System.out.print("Please enter the " + i +"ith element : ");
            arr[i] = input.nextInt();
            i++;

        }
        int oc = Occ(arr);
        System.out.println("The number of occurence of the given number is " + oc);

    }


    public static int Occ(int[] arr){
        System.out.print("Enter the number you find occurence:");
        int num = input.nextInt();
        int i = 0;
        int occ = 0;
        while (i< arr.length){
            if(arr[i]==num){
                occ ++;
            }
            i++;
        }

        return occ;
    }


}
