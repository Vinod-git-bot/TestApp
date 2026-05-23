package SingletonPattern;

//Double Check Lock 
public class DBConnectionC {
	private static volatile DBConnectionC connection;

	private DBConnectionC() {
	}

	public static DBConnectionC getInstance() {
		if (connection == null) {
			synchronized (DBConnection.class) {
				if (connection == null) {
					connection = new DBConnectionC();
				}
			}
		}
		return connection;
	}
}
