package Strings;

public class CountWords {

    public static void main(String[] args){

        String str="I Love Java";

        int count=0;

        boolean inword=false;

        for(int i=0;i<str.length();i++){

            char ch=str.charAt(i);

            if(ch != ' ' && !inword){
                count++;
                inword=true;
            }
            else if(ch==' '){
                inword=false;
            }
        }

        System.out.println("Number of Words : "+count);






    }



}
