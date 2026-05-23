package PracticeA;

import java.util.*;
import java.util.stream.IntStream;

class Card {
	String id;
	String name;

	public Card(String id, String name) {
		this.id = id;
		this.name = name;
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

}

public class DemoAC {
	public static void main(String[] args) {
		// 3-American Express 4-Master card 5-visa;

		List<Card> ls = List.of(new Card("586778947897895", "MasterCard"), new Card("4586778947897895", "MasterCard"),
				new Card("4586778947897895", "MasterCard"), new Card("4586778947897895", "MasterCard"),
				new Card("5586778947897895", "Visa"), new Card("5586778947897895", "Visa"),
				new Card("5586778947897895", "Visa"), new Card("5586778947897895", "Visa"),
				new Card("3586778947897895", "American Express"), new Card("3586778947897895", "American Express"));

		Set<Card> st = new TreeSet<>((a, b) -> a.getId().compareTo(b.getId()));

		for (Card cs : ls) {
			st.add(cs);
		}
		// results
		for (Card cs : st) {
			if (cs.getId().charAt(0) == '4') {
				System.out.println(cs.getId() + " : " + cs.getName());
			} else if (cs.getId().charAt(0) == '3') {
				System.out.println(cs.getId() + " : " + cs.getName());
			} else if (cs.getId().charAt(0) == '5') {
				System.out.println(cs.getId() + " : " + cs.getName());
			} else {
				System.out.println("Card Not Found");
			}
		}
		
		
		
	}
}
