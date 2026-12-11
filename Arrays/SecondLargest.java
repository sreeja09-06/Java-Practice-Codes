import java.util.*;

class Secondlargest{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array: ");
        int n = sc.nextInt();
        if(n <= 0){
            System.out.println("Enter a valid input");
        }
        int[] num = new int[n];
        System.out.print("Enter the elements of the array: ");
        for(int i = 0; i < n; i++){
            num[i] = sc.nextInt();
        }
        int largest = 0;
        for(int i = 0; i < n; i++){
            if(num[i] > largest){
                largest = num[i];
            }
        }
        int secondLargest = 0;
        for(int i = 0; i < n; i++){
            if(num[i] != largest){
                if(num[i] > secondLargest){
                    secondLargest = num[i];
                }
            }
        }
        System.out.println("The second largest element is: " + secondLargest);
        sc.close();
        
    }
}