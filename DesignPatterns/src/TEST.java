import java.util.*;


class Node{
	Character ch;
	int val;
	public Node(Character ch, int val){
		this.ch=ch;
		this.val=val;
	}
}

public class TEST {
	public static void main(String[] args) {
		String str1="IndiaIsCountryIamfromIndia";
		Map<Character,Integer> hMap=new TreeMap<>();
		
		for(int i=0;i<str1.length();i++) {
			if(hMap.containsKey(str1.charAt(i))) {
				hMap.replace(str1.charAt(i),hMap.get(str1.charAt(i))+1);
			}else {
				hMap.put(str1.charAt(i),1);
			}
		}
	
		System.out.println(hMap);
		Node[] node=new Node[hMap.size()];
		
		int i=0;
		for(Map.Entry<Character,Integer> it: hMap.entrySet()) {
			node[i]=new Node(it.getKey(),it.getValue());
			i++;
		}
		
		
		Arrays.sort(node,(Node a,Node b)->{
			return b.val -a.val;
		});
		
		for(Node nt:node) {
			System.out.println(nt.ch + ":" +nt.val);
		}
		
	}
}
