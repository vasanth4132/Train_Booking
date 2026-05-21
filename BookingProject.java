package week5;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class BookingProject {

	static int id = 1;
	static int availseats = 10, upper = 3, middle = 3, lower = 4, wlLimit = 2;
	static List<Passenger> bookedlist = new ArrayList<Passenger>();
	static List<Passenger> waitinglist = new ArrayList<Passenger>();

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		System.out.println("Welcome To Our Ticket-Booking System");

		while (true) {
			System.out.println("1.Book-Ticket\n2.View-Ticket\n3.View-Waiting List\n4.Cancel-Ticket");
			int choice = s.nextInt();

			switch (choice) {
			case 1:
				System.out.println("Enter Ticket Count");
				int count = s.nextInt();
				int bookingid = id;
				ArrayList<Passenger> Passenger = new ArrayList<Passenger>();
				for (int i = 0; i < count; i++) {
					System.out.println("Enter Your Name");
					String name = s.next();
					System.out.println("Preffered Berth");
					String prefBerth = s.next();
					Berth b = Berth.valueOf(prefBerth);
					Passenger p = new Passenger(id++, name, b, LocalDateTime.now());
					bookedtickets(p);
					Passenger.add(p);
				}
				break;
			case 2:			
			    System.out.println("Booked-List:");
			    for(Passenger p : bookedlist) {
			    	System.out.println("ID : " + p.getPid() + " -- Name : " + p.getName() +" -- prf-berth : " + p.getPrefferedBerth()  + " -- Allo-Berth : " + p.getAllocatedberth() + " -- Booked Time : " + p.getBookedtime());
			    }

			    System.out.println("\nWaiting-List:");
			    for (Passenger p : waitinglist) {
			        System.out.println("ID: " + p.getPid() + " -- Name: " + p.getName() + " -- Waiting No: " + p.getWaitingcount());
			    }
			    
			    break;
			
			case 3:
				System.out.println("Waiting-List : " + waitinglist);
				break;
			case 4:
				System.out.println("Enter Your Passenger Id");
				int passengerid = s.nextInt();
				CancelTicket(passengerid);
				break;
			}
		}
	}

	private static void CancelTicket(int passengerid) {
		List<Passenger> getpassenger = bookedlist.stream().filter(e -> e.getPid() == passengerid)
				.collect(Collectors.toList());
		if (getpassenger.isEmpty()) {
			System.out.println("Passenger Not In Booking-List");
			return;
		}
		if (!waitinglist.isEmpty()) {
			waitinglist.get(0).setAllocatedberth(getpassenger.get(0).getAllocatedberth());
			waitinglist.get(0).setWaitingcount(0);
			bookedlist.add(waitinglist.get(0));
			bookedlist.removeIf(e -> e.getPid() == passengerid);
			waitinglist.remove(0);
			wlLimit--;
		} else {
			increaseberth(getpassenger.get(0).getAllocatedberth());
			bookedlist.removeIf(e -> e.getPid() == passengerid);
			availseats++;
		}
	}

	private static void increaseberth(Berth b) {
		switch (b) {
		case UPPER:
			upper++;
			break;
		case MIDDLE:
			middle++;
			break;
		case LOWER:
			lower++;
			break;
		}
	}

	private static void bookedtickets(Passenger p) {

		if (availseats > 0) {
			Allocatedberth(p);
			String url = "jdbc:mysql://localhost:3306/sys";
			String user = "root";
			String password = "free-fire777";
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
	    	Connection con = DriverManager.getConnection(url, user, password);
	    	String sql = "INSERT INTO Passenger (Passenger_name, berth) VALUES (?, ?)";
	        PreparedStatement stmt = con.prepareStatement(sql);
	    	stmt.setString(1, p.getName());
	    	stmt.setString(2, p.getAllocatedberth().toString());
	    	int res = stmt.executeUpdate();

	    	if (res > 0) {
	    	    System.out.println("Ticket Booked Successfully");
	    	} else {
	    	    System.out.println("Booking Failed");
	    	}
	    	con.close();
	} catch (Exception e) {
		e.printStackTrace();
	} 
			bookedlist.add(p);
			availseats--;
	
		} else if (wlLimit > 0) {
			p.setWaitingcount(waitinglist.size() + 1);
			waitinglist.add(p);
			wlLimit--;
			System.out.println("Ticket Has Been In WaitingList");
		} else {
			System.out.println("Regret");
		}

	}

	private static Connection getConnection() {
		// TODO Auto-generated method stub
		return null;
	}

	private static void Allocatedberth(Passenger p) {
		// TODO Auto-generated method stub
		switch (p.getPrefferedBerth()) {
		case UPPER:
			if (upper > 0) {
				p.setAllocatedberth(Berth.UPPER);
				upper--;
				break;
			}
		case MIDDLE:
			if (middle > 0) {
				p.setAllocatedberth(Berth.MIDDLE);
				middle--;
				break;
			}
		case LOWER:
			if (lower > 0) {
				p.setAllocatedberth(Berth.LOWER);
				lower--;
				break;
			} else if (middle > 0) {
				p.setAllocatedberth(Berth.MIDDLE);
				middle--;
				break;
			} else if (upper > 0) {
				p.setAllocatedberth(Berth.UPPER);
				upper--;
				break;
			}
		}

	}

}
