
package Lec8;

import java.util.Scanner;


public class Capitalize_Name {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] word = s.split("\\s+");
        String newS = "";
        for (String x : word){
            newS += Character.toUpperCase(x.charAt(0));
            for (int i=1 ; i < x.length() ; i++){
                newS += Character.toLowerCase(x.charAt(i));
            }
            newS += " ";
        }
        newS = newS.trim();
        System.out.println(newS);
    }
}
