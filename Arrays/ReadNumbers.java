import java.util.*;

class ReadNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array");
        int n = sc.nextInt();
        int[] num = new int[n];
        System.out.println("Enter the elements of the array");
        for(int i = 0; i <n; i++){
            num[i] = sc.nextInt();
        }
        System.out.println("Entered elements are:");
        for(int i = 0; i<n; i++){
            System.out.print(num[i]+" ");
        }
        sc.close();
    }
}