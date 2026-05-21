package week5;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class jdbcdbstore {
	static int id = 1;
	static int availseats = 10, upper = 3, middle = 3, lower = 4, wlLimit = 2;

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Welcome To Our Ticket-Booking System");
		String url = "jdbc:mysql://localhost:3306/sys";
		String user = "root";
		String password = "free-fire777";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection(url, user, password);
			while (true) {
				System.out.println("1.Book-Ticket\n2.View-Ticket\n3.View-Waiting List\n4.Cancel-Ticket");
				int choice = s.nextInt();
				switch (choice) {
				case 1:
					System.out.println("Enter Your Name");
					String name = s.next();
					System.out.println("Preffered Berth");
					String prefBerth = s.next();
					Berth b = Berth.valueOf(prefBerth);
					try {

						String sqlInsert = "INSERT into Passenger(passenger_name,berth) values(?,?);";
						PreparedStatement stmt = con.prepareStatement(sqlInsert);
				
						stmt.setNString(1, "name");
						stmt.setNString(2, "berth");
						int res = stmt.executeUpdate();
						System.out.println(res);
					} catch (Exception e) {
						e.printStackTrace();
					}
					break;
				case 2:
					String sqlSelect = "SELECT * FROM Passenger";

					try (PreparedStatement stmt = con.prepareStatement(sqlSelect)) {
						
						ResultSet rs = stmt.executeQuery();

						while (rs.next()) {
							int bookedId = rs.getInt("id");
							String bookedName = rs.getString("passenger_name");
							String bookedAllocateBerth = rs.getString("berth");
						
							System.out.println("Id: " + bookedId + " | Name: " + bookedName + " | Bookedberth: " + bookedAllocateBerth );
						}
						System.out.println("------------------------\n");
					} catch (Exception e) {
						e.printStackTrace();
					}
					break;
				case 4:
					System.out.println("Enter Id : ");
					int cancelId = s.nextInt();
					String sqlDelete = "DELETE FROM Passenger WHERE id = ?;";
					PreparedStatement stmt = con.prepareStatement(sqlDelete);
					stmt.setInt(1, cancelId);
					int res = stmt.executeUpdate();
					System.out.println(res);
					if (res > 0) {
						System.out.println("Ticket Canceled.");
					}
				}
			}
		}

		catch (Exception e) {
			e.printStackTrace();
		}

	}

}
