package Fct;

import java.util.function.*;

public class Inbuiltfct {
	public static void main(String[] args) {
		Consumer<Integer> cp = (Integer it) -> {
			int x = it + it;
			System.out.println(x);
		};

		cp.accept(100);

		Supplier<String> sp = () -> {
			return "vinod";
		};

		System.out.println(sp.get());

		Function<Integer, String> fp = (Integer it) -> {
			return it.toString();
		};

		System.out.println(fp.apply(500));

		Predicate<Integer> pp = (Integer it) -> {
			if (it % 2 == 0) {
				return true;
			} else {
				return false;
			}
		};

		System.out.println(pp.test(20));

	}
}
