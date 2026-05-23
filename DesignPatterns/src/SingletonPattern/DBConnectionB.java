package SingletonPattern;

//Synchronization block
public class DBConnectionB {
	private static DBConnectionB connection;

	private DBConnectionB() {
	}

	synchronized public static DBConnectionB getInstance() {
		if (connection == null) {
			connection = new DBConnectionB();
		}
		return connection;
	}
}
