package DecoratorPattern;

public class MushRoom extends TopppingDecorator {
	BasePizza basePizza;

	public MushRoom(BasePizza basePizza) {
		this.basePizza = basePizza;
	}

	@Override
	public int cost() {
		return basePizza.cost() + 25;
	}

}
