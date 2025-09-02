
package Lec8;

import java.util.Scanner;


public class Create_an_Acronym {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        String s = sc.nextLine();
        String[] word = s.split("\\s+");
        String newS = "";
        for (String x : word){
            newS += Character.toUpperCase(x.charAt(0));
        }
        System.out.println(newS);
    }
}