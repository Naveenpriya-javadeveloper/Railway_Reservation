package railwayreservation;

import java.sql.*;
import java.util.*;



public class login {

static String url="jdbc:mysql://localhost:3306/railway_system";
static String user="root";
static String password="0313";

static Scanner sc=new Scanner(System.in);



static void register() throws Exception
{
Connection con=DriverManager.getConnection(url,user,password);

System.out.print("Username: ");
String uname=sc.next();

System.out.print("Password: ");
String pass=sc.next();

String q="INSERT INTO users(username,password) VALUES(?,?)";

PreparedStatement ps=con.prepareStatement(q);

ps.setString(1,uname);
ps.setString(2,pass);

ps.executeUpdate();

System.out.println("Registration Successful");
}


static void login() throws Exception
{
Connection con=DriverManager.getConnection(url,user,password);

System.out.print("Username: ");
String uname=sc.next();

System.out.print("Password: ");
String pass=sc.next();

String q="SELECT * FROM users WHERE username=? AND password=?";

PreparedStatement ps=con.prepareStatement(q);

ps.setString(1,uname);
ps.setString(2,pass);

ResultSet rs=ps.executeQuery();

if(rs.next())
{
int userId=rs.getInt("user_id");

System.out.println("Login Successful");

userMenu(userId);
}
else
{
System.out.println("Invalid Login");
}
}



static void userMenu(int userId) throws Exception
{

while(true)
{
System.out.println("\n1 View Trains");
System.out.println("2 Book Ticket");
System.out.println("3 View My Bookings");
System.out.println("4 cancel ticket");
System.out.println("5 Logout");

int ch=sc.nextInt();

switch(ch)
{
case 1:
	viewTrains();
break;

case 2:
bookTicket(userId);
break;

case 3:
viewBookings(userId);
break;


case 4:
    cancelTicket();
    break;


case 5:
return;
}
}
}

static void viewTrains() throws Exception
{

Connection con=DriverManager.getConnection(url,user,password);

String q="SELECT * FROM trains";

PreparedStatement ps=con.prepareStatement(q);

ResultSet rs=ps.executeQuery();

System.out.println("ID Name Source Destination Seats Price");

while(rs.next())
{

System.out.println(
rs.getInt("train_id")+" "+
rs.getString("train_name")+" "+
rs.getString("source")+" "+
rs.getString("destination")+" "+
rs.getInt("seats")+" "+
rs.getDouble("price")
);

}

}



static void cancelTicket() throws Exception
{
    Scanner sc = new Scanner(System.in);

    Connection con = DriverManager.getConnection(url,user,password);

    System.out.print("Enter PNR Number: ");
    String pnr = sc.next();

    String q1 = "SELECT train_id,seats FROM bookings WHERE pnr=?";
    PreparedStatement ps = con.prepareStatement(q1);
    ps.setString(1,pnr);

    ResultSet rs = ps.executeQuery();

    if(rs.next())
    {
        int trainId = rs.getInt("train_id");
        int seats = rs.getInt("seats");

        String update = "UPDATE trains SET seats = seats + ? WHERE train_id=?";
        PreparedStatement ps2 = con.prepareStatement(update);

        ps2.setInt(1,seats);
        ps2.setInt(2,trainId);

        ps2.executeUpdate();

        String delete = "DELETE FROM bookings WHERE pnr=?";
        PreparedStatement ps3 = con.prepareStatement(delete);

        ps3.setString(1,pnr);

        ps3.executeUpdate();

        System.out.println("Ticket Cancelled Successfully");
    }
    else
    {
        System.out.println("Invalid PNR Number");
    }
}



static void bookTicket(int userId) throws Exception
{

Connection con=DriverManager.getConnection(url,user,password);

System.out.print("Train ID: ");
int trainId=sc.nextInt();

System.out.print("Passenger Name: ");
String pname=sc.next();

System.out.print("Journey Date (YYYY-MM-DD): ");
String date=sc.next();

System.out.print("Seat Class (AC/Sleeper): ");
String seatClass=sc.next();

System.out.print("Seats: ");
int seats=sc.nextInt();

String q="SELECT price,seats FROM trains WHERE train_id=?";
PreparedStatement ps=con.prepareStatement(q);

ps.setInt(1,trainId);

ResultSet rs=ps.executeQuery();

if(rs.next())
{

double price=rs.getDouble("price");
int available=rs.getInt("seats");

if(available>=seats)
{

double total=price*seats;

String pnr="PNR"+(int)(Math.random()*100000);

String insert="INSERT INTO bookings(user_id,train_id,passenger_name,journey_date,seat_class,seats,total_amount,pnr) VALUES(?,?,?,?,?,?,?,?)";

PreparedStatement ps2=con.prepareStatement(insert);

ps2.setInt(1,userId);
ps2.setInt(2,trainId);
ps2.setString(3,pname);
ps2.setString(4,date);
ps2.setString(5,seatClass);
ps2.setInt(6,seats);
ps2.setDouble(7,total);
ps2.setString(8,pnr);

ps2.executeUpdate();

String update="UPDATE trains SET seats=seats-? WHERE train_id=?";
PreparedStatement ps3=con.prepareStatement(update);

ps3.setInt(1,seats);
ps3.setInt(2,trainId);

ps3.executeUpdate();

System.out.println("Booking Successful");
System.out.println("PNR: "+pnr);

}
else
{
System.out.println("Seats Not Available");
}

}

}


static void viewBookings(int userId) throws Exception
{
Connection con=DriverManager.getConnection(url,user,password);

String q="SELECT * FROM bookings WHERE user_id=?";

PreparedStatement ps=con.prepareStatement(q);
ps.setInt(1,userId);

ResultSet rs=ps.executeQuery();

System.out.println("PNR TrainID Passenger Date Class Seats Amount");

while(rs.next())
{
System.out.println(
rs.getString("pnr")+" "+
rs.getInt("train_id")+" "+
rs.getString("passenger_name")+" "+
rs.getString("journey_date")+" "+
rs.getString("seat_class")+" "+
rs.getInt("seats")+" "+
rs.getDouble("total_amount"));
}
}




static void adminlogin() throws Exception
{
	String Admin="admin";
	String apassword="admin123";
	String aname,apass = null;
	Scanner sc = new Scanner(System.in);
	System.out.println("***********railway reservation**************");
	System.out.println();
	System.out.println("Enter Admin username:");
	aname=sc.next();
	if(Admin.equals(aname))
	{
		
	}
	else
	{
		System.out.println("Invalid Admin Username.Try again...");
		System.out.println("Enter Admin username:");
		aname=sc.next();
	}
	System.out.println("Enter Password:");
	apass=sc.next();
	if(apass.equals(apassword))
		{
		System.out.println("Login Sucessfully.......");
		
		admin a=new admin();
		a.main(null);
		}
		else
		{
			System.out.println("Invalid Password.Try Again...");
			System.out.println("Enter Password:");
			apass=sc.next();
			System.out.println("Login sucessfully.......");
			admin a=new admin();
			a.main(null);
			
		}
}

public static void main(String[] args) throws Exception {

while(true)
{
System.out.println("\n===== Railway Reservation =====");
System.out.println("1 admin");
System.out.println("2 Register");
System.out.println("3 Login");
System.out.println("4 Exit");

int ch=sc.nextInt();

switch(ch)
{
case 1:
	adminlogin();
	break;
case 2:
register();
break;

case 3:
login();
break;

case 4:
	System.out.println("Exiting......");
System.exit(0);
}
}
}
}