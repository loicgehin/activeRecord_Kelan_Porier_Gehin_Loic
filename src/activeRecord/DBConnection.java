package activeRecord;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    private static final String SERVER_NAME = "127.0.0.1";
    private static final String PORT_NUMBER = "3306";
    private static String dbName = "testpersonne";
    private static String userName = "root";
    private static String password = "";

    private static Connection connect = null;

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        if (connect == null || connect.isClosed()) {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Properties connectionProps = new Properties();
            connectionProps.put("user", userName);
            connectionProps.put("password", password);

            String urlDB = "jdbc:mysql://" + SERVER_NAME + ":" + PORT_NUMBER + "/" + dbName;
            connect = DriverManager.getConnection(urlDB, connectionProps);
        }
        return connect;
    }

    public static void setNomDB(String nomDB) {
        dbName = nomDB;
        if (connect != null) {
            try {
                if (!connect.isClosed()) {
                    connect.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            connect = null;
        }
    }
}