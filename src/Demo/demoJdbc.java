package Demo;
import java.sql.*;

public class demoJdbc {
	public static void main(String[] args) throws SQLException 
	{
//		step 1 - import package
//		ste[ 2 - load Driver
//		step 3 - register driver
//		step 4 - create a connection
//		step 5 - create a statement
//		step 6 - execute the statement
//		step 7 - close''
		
//	sample value from "user" 
	int sid = 102;
	String sname = "Maximus";
	int marks = 100;
		
	String url = "jdbc:postgresql://localhost:5432/demo";
	String uname = "postgres";
	String pass = "admin123";
//	String sql = "select *  from student"; // view
//	String sql = "insert into student values (4 , 'Jet', 70)"; // insert
//	String sql = "update student set sname='Jeth' where sid=4"; // update
//	String sql = "delete from student where sid=4"; // delete
	//sample not reco, very confusing
//	String sql = "insert into student values ("+ sid +", '"+ sname +"', "+ marks +")";
	// prepared statement - no sql injection
	String sql = "insert into student values (?,?,?)";
	
	
	Connection con = DriverManager.getConnection(url, uname, pass);
//	System.out.println("Connected to the Server");
//	Statement st = con.createStatement();
	
	//insert // update
	// prepared statement
	PreparedStatement st = con.prepareStatement(sql);
	st.setInt(1,sid);
	st.setString(2, sname);
	st.setInt(3, marks);
	st.execute();
	
	
	// Print 
//	ResultSet rs = st.executeQuery(sql);
//	rs.next();
//	String name = rs.getString("sname");
//	System.out.println("The name of the student is " + name);

//	while(rs.next()) {
//		System.out.print(rs.getInt(1) + " - ");
//		System.out.print(rs.getString(2) + " - ");
//		System.out.println(rs.getInt(3));
//	}
//	
	con.close();
	System.out.println("Connection close");
	
	

	} 
}
