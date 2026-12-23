package place;
import java.util.*;
public class studentdetails {

	public static void main(String[] args) {
		Scanner  sc=new Scanner(System.in);
		System.out.println("enter student  name:");
		String name=sc.nextLine();
		
		System.out.println("enter student  roll number:");
		int n=sc.nextInt();
		
		System.out.println("enter age:");
		int age=sc.nextInt();
		
		System.out.println("enter Gender:");
		String gender=sc.next();
		
		System.out.println("enter percentage:");
		float per=sc.nextFloat();
		
		System.out.println("enter garde:");
		char grade=sc.next().charAt(0);
		
		

        System.out.println("\n--- Student Details ---");
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + n);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Percentage: " + per+"%");
        System.out.println("Grade: " + grade);
		
		
		

	}

}
