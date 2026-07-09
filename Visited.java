package Striiing;

import java.util.Arrays;

public class Visited {
    public static int num(String a){
        int nu=0;
        int i=0;
        int n=a.length();
        for( i=0;i<n;i++){
            if(a.charAt(i)>='0' && a.charAt(i)<='9'){
                break;
            }
        }
        return Integer.parseInt(a.substring(i));
    }

    public static void main(String[] args) {
        String ar[]={"Anurag55","Sachin64","Shweta88","Kaami100","Paaani82","Paani65","Hellno82"};
        int n=ar.length;
        String res[]=new String[n];
        int visite[]=new int[n];
        int max=-1;
        for(int i=0;i<n;i++){
            max=-1;
            String temp="";
            int k=0;
            for(int j=0;j<n;j++){
                if(visite[j]==1){
                        continue;
                    }
                int q=num(ar[j]);
                  if(q>max){
                      max=q;
                      k=j;
                  }
            }

            res[i]=ar[k];
            visite[k]=1;
        }

        System.out.println(Arrays.deepToString(res));


    }
}
