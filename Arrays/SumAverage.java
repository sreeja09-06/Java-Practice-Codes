import java.util.*;

class SumAverage {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number od elements int the array: ");
        int n = sc.nextInt();
        int[] num = new int[n];
        System.out.println("Enter the elements of the array: ");
        for(int i=0; i<num.length; i++){
            num[i] = sc.nextInt();
        }
        double sum = 0;
        for(int i = 0; i < num.length; i++){
            sum = sum + num[i];
        }
        System.out.println("Sum of the elements in the array is: " + sum);
        double average = sum / num.length;
        System.out.println("Average of the elements in the array is: " + average);
        sc.close();
    }
}
