package BackTracking;

import java.util.*;
public class GenerateAllBinaryStrings {

    static ArrayList<String> strBin(int n){
        ArrayList<String>res=new ArrayList<>();
        bt(n,"",res);
        return res;
    }

    static void bt(int n,String str,ArrayList<String>res){
        if(str.length()==n){
            res.add(str);
            return;
        }
        bt(n,str+"0",res);
        bt(n,str+"1",res);
    }
    public static void main(String[] args) {
        int n=3;
        System.out.println(strBin(n));
    }
}
