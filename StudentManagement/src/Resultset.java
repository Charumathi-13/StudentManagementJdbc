import java.sql.*;

public class Resultset {
	public static void main(String[] args) {
		String url = "jdbc:mysql://127.0.0.1:3306/batch";
		String username = "root";
		String password = "12345";
		try {
			Connection con = DriverManager.getConnection(url, username, password);
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery("select * from btp");
			ResultSetMetaData rsm = rs.getMetaData();
			System.out.println("Column count " + rsm.getColumnCount());
			System.out.println("Column specific name " + rsm.getColumnName(1));
			for(int i=1; i<=rsm.getColumnCount(); i++) {
				System.out.println("Column name " + rsm.getColumnName(i));
				System.out.println("Column type " + rsm.getColumnTypeName(i));
	}
			}catch(Exception e) {
			e.printStackTrace();
			
		}
	}

}
