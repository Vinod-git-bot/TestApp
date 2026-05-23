package SingletonPattern;

//Eager Initialization.(At the time of class loading object will be created).
public class DBConnection {
	private static DBConnection connection = new DBConnection();

	private DBConnection() {

	}

	public static DBConnection getInstance() {
		return connection;
	}
}
