import java.util.*;
public class CopyArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements in the array: ");
        int n = sc.nextInt();
        int[] originalArray = new int[n];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            originalArray[i] = sc.nextInt();
        }
        System.out.println("Original array elements are: ");
        for(int i = 0; i < n; i++) {
            System.out.print(originalArray[i] + " ");
        }
        int[] copiedArray = new int[n];
        System.out.println("\nCopied array elements are: ");
        for (int i = 0; i < n; i++) {
            copiedArray[i] = originalArray[i];
            System.out.print(copiedArray[i] + " ");
        }
        System.out.println();
        sc.close();
    }
}
