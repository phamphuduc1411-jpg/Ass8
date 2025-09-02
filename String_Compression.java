package Lec8;

import java.util.Scanner;

public class String_Compression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        StringBuilder newS = new StringBuilder();
        int dem = 1;  
        for (int i = 1; i <= s.length(); i++) {
            if (i < s.length() && s.charAt(i) == s.charAt(i - 1)) {
                dem++;
            } else {
                newS.append(s.charAt(i - 1)).append(dem);
                dem = 1;
            }
        }
        System.out.println(newS.toString());
    }
}
