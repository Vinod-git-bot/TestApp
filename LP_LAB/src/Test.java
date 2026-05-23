import java.util.*;


public class Test  { 
	
	public static void main(String[] args) {
		
		String str=new String("beautifully organized function");
		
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
    	//System.out.println(uniq[ind]);
//***********************************************************************************************  	
    	int sameIndexValue=MAX;
    	ArrayList sameIndexNUM=new  ArrayList();
    	ArrayList sameIndexCHAR=new  ArrayList();
    			
    	for(int i=0;i<t.size();i++) {
    		if(arrMAX[i]==sameIndexValue) {
    			sameIndexNUM.add(i);
    			sameIndexCHAR.add(uniq[i]);
    		}
    	}
    	
    	System.out.println("+++++++++++++++++++++++++++");
    	System.out.println(sameIndexCHAR);
    	System.out.println(sameIndexNUM);
    	System.out.println("+++++++++++++++++++++++++++");
    	
    	
    	
//*******************************************************************************************

    	String[] myTemp=str.split(" ");
    	TreeSet myTreeTemp=new TreeSet();
    	//ArrayList MaxIndexValue=new ArrayList();
    	
    	               //$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$
    					String myFirstString=myTemp[0];
    					Iterator dummy=sameIndexCHAR.iterator();
    					int[] arrvinodtak=new int[sameIndexNUM.size()];
    					int fav=0;
    					while(dummy.hasNext()) {
    						Character ch=(Character)dummy.next();
    						
    							int sofi=myFirstString.indexOf(ch);
    							//MaxIndexValue.add(sofi);
    							arrvinodtak[fav++]=sofi;
    					}
    					
    					int minganesh=arrvinodtak[0];
    					
    					for(int i=0;i<sameIndexNUM.size();i++) {
    						if(arrvinodtak[i]>=0 && arrvinodtak[i]<minganesh) {
    							minganesh=arrvinodtak[i];
    						}
    					}
    					
    					System.out.println(myFirstString.charAt(3));
    					
    					char finalCharOfRes=myFirstString.charAt(3);
    					//System.out.println(MaxIndexValue);
        			   //$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$
     	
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
