package Lec8;

import java.util.Scanner;


public class Find_the_Longest_Common {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        String max = "";
        for (int len = s1.length(); len > 0; len--) {
            for (int i = 0; i + len <= s1.length(); i++) {
                String sub = s1.substring(i, i + len);  
                if (s2.contains(sub)) {
                    max = sub;
                    System.out.println(max);
                    return;
                }
            }
        }
    }
}
