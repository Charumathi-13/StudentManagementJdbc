import java.sql.*;

public class Insertstudent {
	public void insert() {
		try {
			String url = "jdbc:mysql://127.0.0.1:3306/jdbc";
			String username = "root";
			String password = "12345";
			String Query = "insert into first values(?,?,?)";
			Connection con = DriverManager.getConnection(url, username, password);
			PreparedStatement pst = con.prepareStatement(Query);
			pst.setInt(1, 102);
			pst.setString(2, "Bhuvanesh");
			pst.setString(3, "bhuvanesh@gmail.com");
			pst.executeUpdate();
			con.close();
			System.out.println("Inserted successfully");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		Insertstudent obj = new Insertstudent();
		obj.insert();
	}
}
