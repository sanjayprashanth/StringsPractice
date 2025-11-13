package Strings;

public class VowelsAndConsonents {

    public static void main(String[] args) {

        String str="Hello World";

       // str=str.toLowerCase();

        int vowels=0;
        int consonents=0;

        for(int i=0;i<str.length();i++){

            char ch=str.charAt(i);

            if(ch>='a' && ch<='z' || ch>='A' && ch<='Z'){

                if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U'){

                    vowels++;
                }
                else{
                    consonents++;
                }
            }
        }

        System.out.println("No of Vowels : "+vowels);
        System.out.println("No of Consonents : "+consonents);


    }
}
