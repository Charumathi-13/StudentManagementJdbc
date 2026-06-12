import java.sql.*;

public class Getstudent {
	public void get() {
		try {
			String url = "jdbc:mysql://127.0.0.1:3306/jdbc";
			String username = "root";
			String password = "12345";
			String Query = "select * from first";
			Connection con = DriverManager.getConnection(url, username, password);
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(Query);
			while(rs.next()) {
				System.out.println("user id: " + rs.getInt(1));
				System.out.println("user name: " + rs.getString(2));
				System.out.println("user email: " + rs.getString(3));
			}
			con.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		Getstudent obj = new Getstudent();
		obj.get();
	}
}
