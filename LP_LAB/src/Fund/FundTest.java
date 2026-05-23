package Fund;

import java.util.*;
import java.util.stream.Collectors;

class Customer {
	public Integer customerId;
	public List<Integer> subscription;

	public Customer(Integer customerId, List<Integer> subscription) {
		super();
		this.customerId = customerId;
		this.subscription = subscription;
	}

	public List<Integer> getSubscription() {
		return subscription;
	}

}

public class FundTest {
	public static int findMostSubscription(List<Customer> customers) {
		Map<Integer, Integer> freqMap = new HashMap<>();

		for (Customer customer : customers) {
			for (Integer it : customer.getSubscription()) {
				freqMap.put(it, freqMap.getOrDefault(it, 0) + 1);
			}
		}

		Map.Entry<Integer, Integer> most = freqMap.entrySet().stream()
				.reduce((a, b) -> a.getValue() > b.getValue() ? a : b).get();
		return most.getKey();
	}

	public static void main(String[] args) {
		List<Customer> customers = Arrays.asList(new Customer(1, List.of(10, 20, 30, 40)),
				new Customer(2, List.of(20, 30, 40)), new Customer(3, List.of(30, 40)), new Customer(4, List.of(40))

		);

		int mostSubscription = findMostSubscription(customers);
		System.out.println("Most Subscription : " + mostSubscription);
	}
}
