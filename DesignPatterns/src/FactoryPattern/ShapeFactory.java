package FactoryPattern;

public class ShapeFactory {
	public Shape getShape(String value) {
		if (value.equals("Circle")) {
			return new Circle();
		} else if (value.equals("Rectangle")) {
			return new Rectangle();
		}
		return null;
	}
}
