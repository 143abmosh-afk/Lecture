public class sumAndAve {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        int sum = Sum(arr);
        System.out.println("The sum of all elements in the array is " + sum);
        double ave = Average(arr);
        System.out.println("The average of all the element in the arra is " + ave);

    }

    public static int Sum(int[] arr){
        int i = 0;
        int sum = 0;
        while (i< arr.length){
            sum +=arr[i];
            i++;
        }
        return sum;

    }

    public static double Average(int[] arr){
int sum = Sum(arr);
        return (double) sum / arr.length;
    }
}
