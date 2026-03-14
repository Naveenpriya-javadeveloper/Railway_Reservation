package railwayreservation;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSet;
import java.util.Scanner;


	
	 
	 
public class admin {	 
	 static void addTrain() throws Exception
	 {
	     Scanner sc = new Scanner(System.in);
	     String url="jdbc:mysql://localhost:3306/railway_system";
	     String user="root";
	     String pass="0313";
	     Connection con = DriverManager.getConnection(url,user,pass);

	     System.out.print("Train Name: ");
	     String name = sc.next();

	     System.out.print("Source: ");
	     String source = sc.next();

	     System.out.print("Destination: ");
	     String dest = sc.next();

	     System.out.print("Seats: ");
	     int seats = sc.nextInt();

	     System.out.print("Price: ");
	     double price = sc.nextDouble();

	     String q = "INSERT INTO trains(train_name,source,destination,seats,price) VALUES(?,?,?,?,?)";

	     PreparedStatement ps = con.prepareStatement(q);

	     ps.setString(1,name);
	     ps.setString(2,source);
	     ps.setString(3,dest);
	     ps.setInt(4,seats);
	     ps.setDouble(5,price);

	     ps.executeUpdate();

	     System.out.println("Train Added Successfully");
	 }
	 
	 
	 
	 static void updateTrain() throws Exception
	 {
	     Scanner sc = new Scanner(System.in);
	     String url="jdbc:mysql://localhost:3306/railway_system";
	     String user="root";
	     String pass="0313";

	     Connection con = DriverManager.getConnection(url,user,pass);

	     System.out.print("Enter Train ID: ");
	     int id = sc.nextInt();

	     System.out.print("New Seats: ");
	     int seats = sc.nextInt();

	     System.out.print("New Price: ");
	     double price = sc.nextDouble();

	     String q = "UPDATE trains SET seats=?, price=? WHERE train_id=?";

	     PreparedStatement ps = con.prepareStatement(q);

	     ps.setInt(1,seats);
	     ps.setDouble(2,price);
	     ps.setInt(3,id);

	     int rows = ps.executeUpdate();

	     if(rows>0)
	         System.out.println("Train Updated");
	     else
	         System.out.println("Train Not Found");
	 }
	 static void deleteTrain() throws Exception
	 {
	     Scanner sc = new Scanner(System.in);
	     String url="jdbc:mysql://localhost:3306/railway_system";
	     String user="root";
	     String pass="0313";

	     Connection con = DriverManager.getConnection(url,user,pass);

	     System.out.print("Enter Train ID: ");
	     int id = sc.nextInt();

	     String q = "DELETE FROM trains WHERE train_id=?";

	     PreparedStatement ps = con.prepareStatement(q);

	     ps.setInt(1,id);

	     int rows = ps.executeUpdate();

	     if(rows>0)
	         System.out.println("Train Deleted");
	     else
	         System.out.println("Train Not Found");
	 }
	 
	 
	 
	 static void viewTrains() throws Exception
	 {
		 String url="jdbc:mysql://localhost:3306/railway_system";
	     String user="root";
	     String pass="0313";
	     Connection con = DriverManager.getConnection(url,user,pass);

	     String q = "SELECT * FROM trains";

	     PreparedStatement ps = con.prepareStatement(q);

	     ResultSet rs = ps.executeQuery();

	     System.out.println("ID  Name  Source  Destination  Seats  Price");

	     while(rs.next())
	     {
	         System.out.println(
	         rs.getInt("train_id")+"   "+
	         rs.getString("train_name")+"   "+
	         rs.getString("source")+"   "+
	         rs.getString("destination")+"   "+
	         rs.getInt("seats")+"   "+
	         rs.getDouble("price"));
	     }
	 }



	public static void main(String[] args) throws Exception {
	
			    Scanner sc = new Scanner(System.in);

			    while(true)
			    {
			        System.out.println("\n===== ADMIN MENU =====");
			        System.out.println("1 Add Train");
			        System.out.println("2 Update Train");
			        System.out.println("3 Delete Train");
			        System.out.println("4 View Trains");
			        System.out.println("5 Logout");

			        System.out.print("Enter choice: ");
			        int ch = sc.nextInt();

			        switch(ch)
			        {
			            case 1:
			                addTrain();
			                break;

			            case 2:
			                updateTrain();
			                break;

			            case 3:
			                deleteTrain();
			                break;

			            case 4:
			                viewTrains();
			                break;

			            case 5:
			            	System.out.println("Logout successfully......");
			                login l=new login();
			                l.main(args);

			            default:
			                System.out.println("Invalid choice");
			        }
			    }}
}
