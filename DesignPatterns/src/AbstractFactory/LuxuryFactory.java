package AbstractFactory;

import AbstractFactoryPattern.Car;
import AbstractFactoryPattern.LuxuryCar1;
import AbstractFactoryPattern.LuxuryCar2;

public class LuxuryFactory implements AbstractFactory {
	@Override
	public Car getInstance(int price) {
		if (price <= 1000000) {
			return new LuxuryCar1();
		} else if (price > 1000000) {
			return new LuxuryCar2();
		}
		return null;
	}
}