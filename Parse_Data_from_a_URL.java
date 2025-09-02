
package Lec8;

import java.util.Scanner;


public class Parse_Data_from_a_URL {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        String s = sc.nextLine();
        String[] a = s.split("://");
        String protocol = a[0];
        String s2 = a[1];
        String[] b = s2.split("/" , 2);
        String domain = b[0];
        String path = "/" + b[1];
        System.out.println("Protocol : " + protocol);
        System.out.println("Domain : " + domain);
        System.out.println("Path : " + path);
    } 
}
