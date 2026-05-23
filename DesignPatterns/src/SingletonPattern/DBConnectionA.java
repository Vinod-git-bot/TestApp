package SingletonPattern;

//Lazy Initialization.(Object will be created only when required).
public class DBConnectionA {
	private static DBConnectionA connection;

	private DBConnectionA() {
	}

	public static DBConnectionA getInstance() {
		if (connection == null) {
			connection = new DBConnectionA();
		}
		return connection;
	}
}
