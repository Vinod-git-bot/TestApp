
import java.io.*;
import java.util.*;


public class Solution {
    
    public static void main(String[] args) {

                Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        
        TreeSet t=new TreeSet();
        
        for(int i=0;i<str.length();i++) {
            if(str.charAt(i)!=' ') {
                t.add(str.charAt(i));
            }
        }
    /*    
        System.out.println(t);
        System.out.println(t.size());
        System.out.println();
    */
//*******************************************************************************************
        int[] arrMAX=new int[t.size()];
        char[] uniq=new char[t.size()];
        int z=0,x=0;
        
        Iterator it=t.iterator();
        while(it.hasNext()) {
             Character pt=(Character)it.next();
             uniq[x++]=pt;
             int count=0;
             for(int i=0;i<str.length();i++) {
                 if(str.charAt(i)==pt) {
                     count++;
                 }
             }
             
             arrMAX[z++]=count;
             
        }
        
        int MAX=0;
        int ind=0;
        for(int i=0;i<t.size();i++) {
            //System.out.print(uniq[i]+"->"+arrMAX[i]+"   ");
            if(arrMAX[i]>MAX) {
                MAX=arrMAX[i];
                ind=i;
            }
        }
/*
        System.out.println();
        System.out.println(uniq[ind]+"->"+arrMAX[ind]+"   ");    
        System.out.println();
*/
        System.out.println(uniq[ind]);
//*******************************************************************************************

        String[] myTemp=str.split(" ");
        TreeSet myTreeTemp=new TreeSet();
        
        for(int i=0;i<myTemp.length;i++) {
            myTreeTemp.add(myTemp[i]);
        }
        
        //System.out.println(myTreeTemp);
        
        Iterator myT=myTreeTemp.iterator();
        
        int[] gan=new int[myTemp.length];
        String[] ganiboy=new String[myTemp.length];
        
        
        int g=0;
        int gb=0;
        while(myT.hasNext()) {
            String vin=(String)myT.next();
            ganiboy[gb++]=vin;
            int count=0;
            for(int i=0;i<vin.length();i++) {
                if(uniq[ind]==vin.charAt(i)) {
                    count++;
                }
            }
            
            gan[g++]=count;
        }
        
        int MAXG=0;
        int indG=0;
        
        for(int i=0;i<myTreeTemp.size();i++) {
            //System.out.print(ganiboy[i]+"->"+gan[i]+"   ");
            if(gan[i]>MAXG) {
                MAXG=gan[i];
                indG=i;
            }
        }
/*
        System.out.println();
        System.out.println(ganiboy[indG]+"->"+gan[indG]+"   ");    
        
 */       
        System.out.println(ganiboy[indG]); 
//********************************************************************************************
        System.out.println(arrMAX[ind]);  
    }
}