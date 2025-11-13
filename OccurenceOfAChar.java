package Strings;

import java.util.Scanner;
import java.util.Arrays;

public class OccurenceOfAChar {

    public static void main(String[] args) {

        String str="banana";

        int count=0;

        char[] ch=str.toCharArray();

        for(int i=0;i<str.length();i++){

            if(ch[i]=='a'){
                count++;
            }

        }
        System.out.println(count);







    }


}
