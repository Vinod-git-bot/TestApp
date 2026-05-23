package AbstractFactory;

public class AbstractFactoryProducer {
	public AbstractFactory getFactoryInstance(String value) {
		if (value.equals("Ecnomic")) {
			return new EcnomicFactory();
		} else if (value.equals("Luxury")) {
			return new LuxuryFactory();
		}
		return null;
	}
}
