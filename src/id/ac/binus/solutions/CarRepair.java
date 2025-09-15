package id.ac.binus.solutions;

/*
 * smell code : duplicate code
 * reason : copy paste karena penggunaan atau menampilkan data yang sama berulang kali
 * solution : extract method
 */

/*
 * smell code : primitive obsession
 * reason : developer 
 */

import java.util.Scanner;
import java.util.ArrayList;

public class CarRepair {
	
	Scanner java = new Scanner(System.in);

	ArrayList<Car> carDetail= new ArrayList<>();
	Car car;

	boolean isBetween(int low, int high,int value){
		if(value<low) return false;
		if(value>high) return false;
		return true;
	}
	
	private void clearScreen() {
		for(int i=0;i<25;i++){
			System.out.println();
		}
	}
	
	private void clearScreen2() {
		for(int j=0;j<80;j++){
			System.out.print("-");
		}
	}
	
	private void CarDetail() {
		for(int i=0;i<carDetail.size();i++){
			System.out.println("Car No."+(i+1));
			System.out.println(carDetail.get(i).getNameCar()+" - "+carDetail.get(i).getRateCar()+"/10.0");
			System.out.println("\tEngine - "+carDetail.get(i).getNameEngine());
			System.out.println("\t\tPower: "+carDetail.get(i).getPowerEngine()+" hp\n");
			System.out.println("\tTires - "+carDetail.get(i).getNameTire());
			System.out.println("\t\tRadius: "+carDetail.get(i).getRadTire()+"\"");
			clearScreen2();
			System.out.println();
		}
	}
	
	private void carRemove(int idx) {
		carDetail.remove(idx);

	}
	
	private void carMenu() {
		System.out.println("1. View Car Spesification");
		System.out.println("2. Delete Car");
		System.out.println("3. Exit");
	}
	
	private void addCar(String nameCar, float rateCar, String nameEngine, int powerEngine, String nameTire, int radTire) {
		car = new Car(nameCar, rateCar, nameEngine, powerEngine, nameTire, radTire);
		carDetail.add(car);
	}
		
	private int validateIdx(int idx) {
		do{
			System.out.printf("Which one you want to delete [1-%d]? ",carDetail.size());
			idx = java.nextInt(); java.nextLine();
		}while(!isBetween(1,carDetail.size(),idx));
		
		return idx;
	}
	
	public CarRepair() {
		addCar("Mazda RX-8", 8.9f, "Mazda 13B-MSP Renesis", 247, "PROXES R1R", 18);
		addCar("Acura NSX",9.3f, "Longitudinally mounted 3.5L Twin-Turbo V6", 480, "Ventus V2",16 );
		addCar("BMW M4",9.1f, "3.0 L S55B30T0 twin turbo I6", 425, "Azenis FK510", 19);
		
		int n = 0;
		
		do{
			clearScreen();
			carMenu();
			do{
				System.out.print("Choose: ");
				n = java.nextInt(); java.nextLine();
			}while(!isBetween(1,2,n));
			
			switch(n){
			
			case 1:
				clearScreen();
				clearScreen2();
				System.out.println();
				CarDetail();
				java.nextLine();
				break;
				
			case 2:
				clearScreen();
				clearScreen2();
				System.out.println();
				CarDetail();
				int idx=0;
				validateIdx(idx);
				idx--;
				carRemove(idx);
				System.out.println("Delete Success!");
				java.nextLine();
				break;
			}
		}while(n!=3);
	}

	public static void main(String[] args) {
		new CarRepair();

	}
}
