package Fct;

public class Lamdaexp {
	public static void main(String[] args) {
		Addnumber<Integer, Integer> sp = (Integer val1, Integer val2) -> {
			int sum = val1 * val2;
			System.out.println(sum);
		};

		sp.add(10, 30);

		DeleteNumber<Integer, Integer> dt = (Integer l1, Integer l2) -> {
			int diff = l1 - l2;
			System.out.println(diff);
		};

		dt.delete(50, 100);
	}
}
