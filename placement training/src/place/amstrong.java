package place;
import java.util.*;
import java.lang.Math;


public class amstrong {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int na =sc.nextInt();
		int n =na;
		int n1=na;
		int sum=0;
		int count=0;
		
		while(n>0) {
			int rem=n%10;
			count++;
			n=n/10;
		}
		while(n1>0) {
			int temp=n1%10;
			sum=(int)Math.pow(temp, count)+sum;
			n1=n1/10;
			
		}
		
		if(na==sum) {
			System.out.println("amstrong");
		}
		
	}

}
