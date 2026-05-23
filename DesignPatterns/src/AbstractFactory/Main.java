package AbstractFactory;

import AbstractFactoryPattern.Car;

public class Main {
	public static void main(String[] args) {
		AbstractFactoryProducer abstractFactoryProducer = new AbstractFactoryProducer();
		AbstractFactory abstractFactory = abstractFactoryProducer.getFactoryInstance("Ecnomic");
		Car car = abstractFactory.getInstance(3500000);
		int speed = car.getTopSpeed();
		System.out.println(speed);
	}
}
