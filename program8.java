import java.util.*;
class Pattern8{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number : ");
		int n = sc.nextInt();

		for(int i=10;i>=1;i--){
			System.out.print(n*i);
			if(i>1) System.out.print(",");
		}
	}
}
