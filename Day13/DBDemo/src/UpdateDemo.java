import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateDemo {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		//step 2
				Class.forName("com.mysql.cj.jdbc.Driver");
				
				//step 3
				String url="jdbc:mysql://localhost:3306/ebook";
				Connection con = DriverManager.getConnection(url,"root","12345");
				System.out.println("Connection done.");
				
				//step 4
				String query="Update book Set Title= ?, price=? where book_id=?";
				PreparedStatement ps= con.prepareStatement(query);
				ps.setString(1, "new Mongo db");
				ps.setFloat(2, 600.34f);
				ps.setInt(3,456);
				
				
				int res= ps.executeUpdate();
				if(res>0)
					System.out.println("Record Updated Successfully "+res);
				//step 5
				
				ps.close();
				con.close();

	}


}
