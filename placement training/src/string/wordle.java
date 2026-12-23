package string;
import java.util.*;
public class wordle {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		String str1=sc.next();
		
		for(int i=0;i<str.length();i++) {
			
			if(str.charAt(i)==(str1.charAt(i))) {
				System.out.print("M");
			}else {
				System.out.print("B");
			}
		}
				

	}

}
