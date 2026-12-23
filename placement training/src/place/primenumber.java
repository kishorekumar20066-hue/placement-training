package place;
import java.util.Scanner;
class primenumber{
	public static  void  main (String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number:");
		int n=sc.nextInt();
		int countPrime=1;
		for(int num=2;countPrime<=n;num++) {
			int count=0;{
				for(int i=1;i<=num;i++) {
					if(num%i==0) {
						count++;
					}
				}
				if(count==2) {
					System.out.println(num);
					countPrime++;
				}
			}
		}
	}
}