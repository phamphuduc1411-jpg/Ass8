
package Lec8;

import java.util.Scanner;


public class Count_Words {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        String s = sc.nextLine();
        s = s.trim();
        String[] word = s.split("\\s+");
        System.out.println(word.length);
    }
}