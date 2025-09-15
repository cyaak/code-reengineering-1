package id.ac.binus.solutions;

public class Car {

	private String nameCar;
	private float rateCar;
	private String nameEngine;
	private int powerEngine;
	private String nameTire;
	private int radTire;
	
	public Car(String nameCar, float rateCar, String nameEngine, int powerEngine, String nameTire, int radTire) {
		super();
		this.nameCar = nameCar;
		this.rateCar = rateCar;
		this.nameEngine = nameEngine;
		this.powerEngine = powerEngine;
		this.nameTire = nameTire;
		this.radTire = radTire;
	}
	
	public String getNameCar() {
		return nameCar;
	}
	public float getRateCar() {
		return rateCar;
	}
	public String getNameEngine() {
		return nameEngine;
	}
	public int getPowerEngine() {
		return powerEngine;
	}
	public String getNameTire() {
		return nameTire;
	}
	public int getRadTire() {
		return radTire;
	}
	
	
	

}
