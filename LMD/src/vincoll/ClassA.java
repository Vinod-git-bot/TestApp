package vincoll;

import java.util.*;

class Pair {
	int a;
	int b;

	public Pair(int a, int b) {
		this.a = a;
		this.b = b;
	}
}

public class ClassA {
	public static void main(String[] args) {
		Set<Pair> st = new HashSet<>();
		st.add(new Pair(10, 4));
		st.add(new Pair(1, 4));
		

		
	}

}
