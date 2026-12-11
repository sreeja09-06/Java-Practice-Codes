import java.util.*;

class ReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements in the array: ");
        int n = sc.nextInt();
        int[] num = new int[n];
        System.out.print("Enter the elements of the array: ");
        for(int i = 0; i < num.length; i++){
            num[i] = sc.nextInt();
        }
        System.out.println("Reversed array is:");
        for(int i = num.length-1; i >= 0; i--){
            System.out.print(num[i] + " ");
        }
        sc.close();
    }
}
