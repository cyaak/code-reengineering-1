package id.ac.binus.solutions;

import java.util.Scanner;


public class HotelReservation {
	
	public static int priceRoom(String roomtype) {
		if(roomtype.equalsIgnoreCase("economy")){
			return  350000;
		}
		else if(roomtype.equalsIgnoreCase("suit")){
			return  450000;
		}
		else if(roomtype.equalsIgnoreCase("precident")){
			return  600000;
		}
		else {
			return 0;
		}
		
	}
	
	public static void HotelRes() {
		Scanner in = new Scanner(System.in);
		String name;
		String address;
		int totalPrice = 0;
		long roomprice = 0;
		int daysrent = 0;
		int totalofRoom = 0;
		
		System.out.println("Visitor's name : ");
		name = in.next();
		System.out.println("Visitor's address : ");
		address = in.next();
		System.out.println("how many room?");
		totalofRoom = in.nextInt();
		System.out.println("how many days?");
		daysrent = in.nextInt();
		
		String[] roomtype = new String[totalofRoom];
		
		for (int i = 0; i < totalofRoom; i++) {
			System.out.println("Type of room");
			roomtype[i] = in.next();
			roomprice = priceRoom(roomtype[i]);
			
			totalPrice += (daysrent*roomprice); 
		}
		System.out.println("Total : " + totalPrice);
	}
	
	
	public static void main(String[] args) {
		HotelRes();
	}
}
