package DecoratorPattern;

public class ExtraChesse extends TopppingDecorator {
	BasePizza basePizza;

	public ExtraChesse(BasePizza basePizza) {
		this.basePizza = basePizza;
	}

	@Override
	public int cost() {
		return basePizza.cost() + 15;
	}

}
