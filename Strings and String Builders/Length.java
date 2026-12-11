import java.util.*;

public class Length {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = sc.nextLine();
        int n = str.length();
        System.out.println("Length of the string: " + n);
        for(int i = 0; i < n; i++){
            System.out.println(str.charAt(i));
        }
        sc.close();
    }

}