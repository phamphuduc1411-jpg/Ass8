
package Lec8;

import java.util.Arrays;
import java.util.Scanner;

public class Check_for_Anagrams {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    String s1 = sc.nextLine().toLowerCase();
    String s2 = sc.nextLine().toLowerCase();
    if (s1.length() != s2.length()) {
        System.out.println("The two strings are not Anagrams");
        return;
    }
    char[] c1 = s1.toCharArray();
    char[] c2 = s2.toCharArray();
    Arrays.sort(c1);
    Arrays.sort(c2);
    boolean check = true;
    for (int i=0 ; i < c1.length ; i++){
        if (c1[i] != c2[i]){
            check = false;
            break;
    }
    }
    if (check) System.out.println("The two strings are Anagrams.");
    else System.out.println("The two strings are not Anagrams.");
}
}
