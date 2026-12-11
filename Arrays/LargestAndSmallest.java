import java.util.*;

class LargestAndSmallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements in the array: ");
        int n = sc.nextInt();
        int[] number = new int[n];
        System.out.print("Enter the elements in the array: ");
        for(int i = 0; i < number.length;i++){
            number[i] = sc.nextInt();
        }
        int largest = number[0];
        int smallest = number[0];
        for(int i = 0; i < number.length; i++){
            if(largest < number[i]){
                largest = number[i];
            }
            if(smallest > number[i]){
                smallest = number[i];
            }
            
        }
        System.out.println("Largest number: "+largest);
        System.out.println("Smallest number: "+smallest);
        sc.close();
    }
}