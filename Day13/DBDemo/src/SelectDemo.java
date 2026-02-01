import java.sql.*;
public class SelectDemo {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		//step 2
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//step 3
		String url="jdbc:mysql://localhost:3306/ebook";
		Connection con = DriverManager.getConnection(url,"root","12345");
		System.out.println("Connection done.");
		
		//step 4
		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery("Select * from book");
		while(rs.next())
		{
			
			System.out.println(rs.getInt(1) +" "+rs.getString(3)+" "+rs.getFloat(6));
		}
		
		//step 5
		rs.close();
		st.close();
		con.close();

	}

}


