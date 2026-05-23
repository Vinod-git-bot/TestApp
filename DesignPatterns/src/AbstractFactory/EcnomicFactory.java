package AbstractFactory;

import AbstractFactoryPattern.Car;
import AbstractFactoryPattern.EcnomicCar1;
import AbstractFactoryPattern.EcnomicCar2;

public class EcnomicFactory implements AbstractFactory {
	@Override
	public Car getInstance(int price) {
		if (price <= 300000) {
			return new EcnomicCar1();
		} else if (price > 300000) {
			return new EcnomicCar2();
		}
		return null;
	}
}
