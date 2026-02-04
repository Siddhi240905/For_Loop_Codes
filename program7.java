import java.util.*;
class Pattern7{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		int prod = 1;
		for(int i=1;i<=10;i++){
			prod = n * i;
			System.out.print(prod);
			if(i<10) System.out.print(",");
		}
	}
}
