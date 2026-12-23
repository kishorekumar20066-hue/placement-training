package place;
import java.util.*;


public class staement {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			if (i==7) {
				
				break;
			}
			System.out.print(i+" ");
			
			
		}
		System.out.println();
		for(int i=1;i<=n;i++) {
			if(i%2==0) {
				continue;
				
			}System.out.print(i+" ");
		}

	}

}
