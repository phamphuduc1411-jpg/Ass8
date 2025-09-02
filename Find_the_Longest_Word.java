
package Lec8;

import java.util.Scanner;


public class Find_the_Longest_Word {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        String s = sc.nextLine();
        String[] a = s.split("\\s+");
        int max = Integer.MIN_VALUE;
        int index = 0;
        for (int i=0 ; i < a.length ; i++){
            if (max < a[i].length()){
                max = a[i].length();
                index = i;
            }
        }
        System.out.println("The Longest Word is : " + a[index]);
    }
}
