package Strings;

public class ToggleCase {

    public static void main(String[] args) {

        String str="HeLLo";

        String Result="";

        for(int i=0;i<str.length();i++){

            char ch=str.charAt(i);

            if(Character.isUpperCase(ch)){
                Result+=Character.toLowerCase(ch);

            }
            else if(Character.isLowerCase(ch)){
                Result+=Character.toUpperCase(ch);
            }
            else{
                Result+=ch;
            }


        }

        System.out.println(Result);



    }


}
