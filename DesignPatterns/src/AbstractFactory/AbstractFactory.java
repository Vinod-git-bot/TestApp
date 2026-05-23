package AbstractFactory;

import AbstractFactoryPattern.Car;

public interface AbstractFactory {
	public Car getInstance(int price);
}
