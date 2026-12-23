package place;
import java.util.*;


public class palindrome {

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		System.out.println("enter a number:");
		int na=sc.nextInt();
		String name=sc.next();
		int n=na;
		int num=0;
		while(n>0) {
			int temp=n%10;
			num=(num*10)+temp;
			n=n/10;
		}
		if(num==na) {
			System.out.println("PALINDROME");
		}
		else
			System.out.println("NOT PALINDROME");
		

	}

}
