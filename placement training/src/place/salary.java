package place;

import java.util.Scanner;

public class salary {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("basic salary:");
        float basic = sc.nextFloat();

        float HRA = (basic * 20) / 100;
        System.out.println("HRA: " + HRA);

        float da = (basic * 10) / 100;
        System.out.println("DA: " + da);

        float ds = basic + HRA + da;

        System.out.println("GROSS SALARY: " + ds);
    }
}