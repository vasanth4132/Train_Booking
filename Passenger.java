package week5;

import java.time.LocalDateTime;

enum Berth{
	 UPPER,
	 MIDDLE,
	 LOWER;
 }
public class Passenger {
         private int passengerid;
         
         private String name;
         
         private Berth prefferedBerth;
         
         private Berth Allocatedberth;
         
         private LocalDateTime bookedtime;
         
         private  Integer waitingcount;
         
         private int bookingid;

		 public int getPid() {
			 return passengerid;
		 }

		 public void setPid(int pid) {
			 this.passengerid = pid;
		 }

		 public String getName() {
			 return name;
		 }

		 public void setName(String name) {
			 this.name = name;
		 }

		 public Berth getPrefferedBerth() {
			 return prefferedBerth;
		 }

		 public void setPrefferedBerth(Berth prefferedBerth) {
			 this.prefferedBerth = prefferedBerth;
		 }

		 public Berth getAllocatedberth() {
			 return Allocatedberth;
		 }

		 public void setAllocatedberth(Berth allocatedberth) {
			 Allocatedberth = allocatedberth;
		 }

		 public LocalDateTime getBookedtime() {
			 return bookedtime;
		 }

		 public void setBookedtime(LocalDateTime bookedtime) {
			 this.bookedtime = bookedtime;
		 }

		 public Integer getWaitingcount() {
			 return waitingcount;
		 }

		 public void setWaitingcount(Integer waitingcount) {
			 this.waitingcount = waitingcount;
		 }
		 
		 public Integer getBookingid() {
			 return bookingid;
		 }
		 
		 public void setBookingid(Integer bookingid) {
			 this.bookingid = bookingid;
		 }

		 public Passenger(int passengerid, String name, Berth prefferedBerth, LocalDateTime bookedtime) {
			this.passengerid = passengerid;
			this.name = name;
			this.prefferedBerth = prefferedBerth;
			this.bookedtime = bookedtime;
		 }

		 @Override
		 public String toString() {
			return "Passenger [passengerid=" + passengerid + ", name=" + name + ", prefferedBerth=" + prefferedBerth
					+ ", Allocatedberth=" + Allocatedberth + ", bookedtime=" + bookedtime + ", waitingcount="
					+ waitingcount + "]";
		 }	 
}