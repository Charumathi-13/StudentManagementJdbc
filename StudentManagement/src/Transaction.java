import java.sql.*;

public class Transaction {
		public static void main(String[] args) {
			String url = "jdbc:mysql://127.0.0.1:3306/jdbc";
			String username = "root";
			String password = "12345";
			String Query = "insert into first values(?,?,?)";
			String Query1 = "update first set name = 'CharuP' where id = 104";
			try {
				Connection con = DriverManager.getConnection(url, username, password);
				con.setAutoCommit(false);
				PreparedStatement pst = con.prepareStatement(Query);
				pst.setInt(1, 104);
				pst.setString(2, "charu");
				pst.setString(3, "charup@gmail.com");
				pst.executeUpdate();
				PreparedStatement pst1 = con.prepareStatement(Query1);
				pst1.executeUpdate();
				con.commit();
				con.close();
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
}
