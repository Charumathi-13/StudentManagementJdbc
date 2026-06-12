import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Deletestudent {
	public void delete() {
		try {
			String url = "jdbc:mysql://127.0.0.1:3306/jdbc";
			String username = "root";
			String password = "12345";
			String Query = "delete from first where id = 101";
			Connection con = DriverManager.getConnection(url, username, password);
			PreparedStatement pst = con.prepareStatement(Query);
			pst.executeUpdate();
			con.close();
			System.out.println("Deleted successfully");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		Deletestudent obj = new Deletestudent();
		obj.delete();
	}
}
