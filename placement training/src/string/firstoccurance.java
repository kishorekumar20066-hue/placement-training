package string;

import java.util.*;

public class firstoccurance {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String haystack = sc.next();
        String needle = sc.next();

        for(int i = 0; i <= haystack.length() - needle.length(); i++) {

            if(haystack.substring(i, i + needle.length()).equals(needle)) {
                System.out.println(i);
                return;
            }
        }

        System.out.println(-1);
    }
}