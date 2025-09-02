
package Lec8;

import java.util.Scanner;


public class Reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        String s = sc.nextLine();
        String[] word = s.split("\\s+");
        String newS ="";
        for (int i = word.length-1; i >=0 ; i--){
            newS += word[i];
            newS += " ";
        } 
        newS = newS.trim();
        System.out.println(newS);
    }
}
