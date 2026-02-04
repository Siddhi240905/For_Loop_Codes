import java.util.*;
class Pattern3{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
	
		System.out.println("Enter the number : ");
		int N = sc.nextInt();
		for(int i=100;i<100+N;i++){
			System.out.print(i);
			if(i<(100+N-1)) System.out.print(",");
		}
	}
}
