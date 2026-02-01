import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteDemo {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		//step 2
				Class.forName("com.mysql.cj.jdbc.Driver");
				
				//step 3
				String url="jdbc:mysql://localhost:3306/ebook";
				Connection con = DriverManager.getConnection(url,"root","12345");
				System.out.println("Connection done.");
				
				//step 4
				String query="Delete from book where book_id=?";
				PreparedStatement ps= con.prepareStatement(query);
				ps.setInt(1,456);
				
				
				int res= ps.executeUpdate();
				if(res>0)
					System.out.println("Record Deleted Successfully "+res);
				//step 5
				
				ps.close();
				con.close();

	}


}
