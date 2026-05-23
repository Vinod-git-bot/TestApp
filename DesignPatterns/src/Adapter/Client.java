package Adapter;

import Adaptee.WeightMachineForBabies;

public class Client {
	public static void main(String[] args) {
		WeightMachineAdapter weightMachineAdapter = new WeightMachineAdapterImpl(new WeightMachineForBabies());
		double weightInKg = weightMachineAdapter.getWeightInkg();
		System.out.println(weightInKg);
	}
}
