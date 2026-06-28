package Striiing;

import java.util.HashSet;


public class PermutaionString {
    public static boolean contains(String sb, String pre,int s,int e){
        HashSet<Character > hs=new HashSet<>();
        int cnt=0;
        for(int i=s;i<=e;i++ ){
            if(hs.contains(sb.charAt(i))){
                return false;
            }
            hs.add(sb.charAt(i));
        }
        for(int i=0;i<pre.length();i++){
            if(hs.contains(pre.charAt(i))){
                cnt++;
            }
        }
        if(cnt==3){
            return true;
        } else
            return false;
    }
    public static void main(String[] args) {
        String sb="aaabcccd";
        String pre="abc";
        int s=0;
        int e=pre.length()-1;
        while(e<sb.length()){
            boolean bool=contains(sb,pre,s,e);
            if(bool){
                System.out.println("Yes, it contains Permutation of " + pre);
                break;
            }
            s++;
            e++;
        }

    }
}
