package DecoratorPattern;

public class MainOrder {
	public static void main(String[] args) {
		// BasePizza + MargheritaPizza
		BasePizza basePizza = new MargheritaPizza();
		System.out.println(basePizza.cost());

		// BasePizza + MargheritaPizza + ExtraChesse
		BasePizza basePizza2 = new ExtraChesse(new MargheritaPizza());
		System.out.println(basePizza2.cost());

		// BasePizza + MargheritaPizza + ExtraChesse + MushRoom
		BasePizza basePizza3 = new MushRoom(new ExtraChesse(new MargheritaPizza()));
		System.out.println(basePizza3.cost());

	}
}
