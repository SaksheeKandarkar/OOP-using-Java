import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;


public class InsertDemo {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		//step 2
				Class.forName("com.mysql.cj.jdbc.Driver");
				
				//step 3
				String url="jdbc:mysql://localhost:3306/ebook";
				Connection con = DriverManager.getConnection(url,"root","12345");
				System.out.println("Connection done.");
				
				//step 4
				String query="Insert into book values(?,?,?,?,?,?)";
				PreparedStatement ps= con.prepareStatement(query);
				ps.setInt(1, 456);
				ps.setString(2, "5467899876");
				ps.setString(3, "MongoDb");
				ps.setString(4, "MongoDb Author");
				ps.setString(5, "Wrox Publication");
				ps.setFloat(6, 400.34f);
				
				
				int res= ps.executeUpdate();
				if(res>0)
					System.out.println("Record Inserted Successfully "+res);
				//step 5
				
				ps.close();
				con.close();

	}

}
