class EvenAndReverse {
	public static void main(String[] args){
		for(int i = 1; i <=100; i++){
			System.out.print(i + " ");
		}
		System.out.println();

		for(int i = 2; i <= 100; i+=2){
			System.out.print(i + " ");
		}
		System.out.println();
		
		for(int i = 100; i >= 1; i--){
			System.out.print(i + " ");
		}
		System.out.println();

		for(int i = 100; i>=2; i -= 2){
			System.out.print(i + " ");
		}
		System.out.println();
	}
}
