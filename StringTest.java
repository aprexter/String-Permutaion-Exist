package Striiing;

import java.util.Scanner;

public class StringTest {
    public static void sting(int n){
        String s="";


        for(int i=0;i<n;i++){
            s=s+(char)('A'+i);
        }
    }
    public static void stingbuff(int n){
        StringBuffer sb=new StringBuffer();



        for(int i=0;i<n;i++){
            sb.append('A'+i);
        }
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        long st1=System.currentTimeMillis();

        sting(n);
        long end1=System.currentTimeMillis();
        System.out.println("String"+(end1-st1));
        long st2=System.currentTimeMillis();

        stingbuff(n);
        long end2=System.currentTimeMillis();
        System.out.println("stringBuufer"+(end2-st2));

    }
}
