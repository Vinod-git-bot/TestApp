package SingletonPattern;

//Bill pugh solution.
public class DBConnectionD {

	private DBConnectionD() {
	}

	private static class DBConnectionHelper {
		private static final DBConnectionD connection = new DBConnectionD();
	}

	public static DBConnectionD getInstance() {
		return DBConnectionHelper.connection;
	}
}
