public class Pattern5 {
    public static void main(String[] args) {
        for(char ch = 'A'; ch <= 'C'; ch++){
            for(char letter = 'A'; letter <= ch; letter++){
                System.out.print(letter + " ");
            }
            System.out.println();
        }
    }
    
}
