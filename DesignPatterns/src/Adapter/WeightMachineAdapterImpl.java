package Adapter;

import Adaptee.WeightMachine;

public class WeightMachineAdapterImpl implements WeightMachineAdapter {
	WeightMachine weightMachine;

	public WeightMachineAdapterImpl(WeightMachine weightMachine) {
		this.weightMachine = weightMachine;
	}

	@Override
	public double getWeightInkg() {
		double weightInPound = weightMachine.getWeightInPounds();
		double weightInKg = weightInPound * 0.5;
		return weightInKg;
	}

}
