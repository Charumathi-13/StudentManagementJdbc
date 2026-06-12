import java.sql.*;

public class Btp {
	public static void main(String[] args) {
		String url = "jdbc:mysql://127.0.0.1:3306/batch";
		String username = "root";
		String password = "12345";
		try {
			Connection con = DriverManager.getConnection(url, username, password);
			Statement st = con.createStatement();
			st.addBatch("insert into btp values (101,'test1','test1@gmail.com')");
			st.addBatch("insert into btp values (102,'test2','test2@gmail.com')");
			st.addBatch("insert into btp values (103,'test3','test3@gmail.com')");
			st.addBatch("insert into btp values (104,'test4','test4@gmail.com')");
			st.executeBatch();
			System.out.println("Batch executed successfully");
			}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
