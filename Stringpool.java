package Striiing;

import java.util.*;

public class Stringpool {
    public static  void inputStr(){
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        sc.next();
        String large="";
        int lar=0;
        for(int i=1;i<=n;i++){
            String line=sc.nextLine();
            if(line.length()>lar){
                lar=line.length();
                large=line;
            }
        }
        System.out.println(large + lar);
    }
    public static void main(String[] args) {
        String a=new String("hello");
        String d=new String("hello");
        Stringpool.inputStr();

    }
}
