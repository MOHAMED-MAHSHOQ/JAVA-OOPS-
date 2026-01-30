package Patterns;

import java.util.Scanner;

public class StringHashing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.next();
        int n=sc.nextInt();
        int[] hash = new int[26];
        //pre compute
        for(int i=0;i<s.length();i++){
            hash[s.charAt(i) -'a']+=1;
        }
        while(n>0) {
            char q = sc.next().charAt(0);
            //fetching
            System.out.println(hash[q-'a']);
        }

    }
}
