import java.util.*;
class Pattern12{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number of rows : ");
		int rows = sc.nextInt();

		System.out.println("Enter String : ");
		String str = sc.next();
		for(int i=0;i<rows;i++){
			for(int j=0;j<rows;j++){
				System.out.print(str+"\t");
			}
		System.out.println();
		}
	}
}
