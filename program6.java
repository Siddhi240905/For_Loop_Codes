import java.util.*;
class Pattern6{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number : ");
		int n = sc.nextInt();

		for(int i=n;i>=10;i--){
			System.out.print(i);
			if(i<=n) System.out.print(",");
		}
	}
}
