package day5;
import java.util.Scanner;


public class newarray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER ARRAY SIZE:");
		int n=sc.nextInt();
		boolean found=false;
		
		int []a=new int[n];
		System.out.println("ENETR TARGET:");
		int target=sc.nextInt();
		System.out.println("ENTER NUMBERS:");
		for(int i=0;i<n;i++) {
			
			a[i]=sc.nextInt();
		}
		
		
		for(int i=0;i<n;i++) {
			if(a[i]==target) {
				found =true;
				System.out.println("FOUND AT INDEX  "+i);
				
			}
		}if(found==false) {
			System.out.println("NOT FOUND");
		}

			
		
			
		
	

	}

}
