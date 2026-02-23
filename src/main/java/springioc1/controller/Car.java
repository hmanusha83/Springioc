package springioc1.controller;

public class Car {

	public Car() {
		System.out.println("car object is created");
	}
	private Engine engine;
	public Car(Engine engine) {
		
		this.engine = engine;
	}
	public Engine getEngine() {
		return engine;
	}
	public void setEngine(Engine engine) {
		this.engine = engine;
	}
	
	void def() {
		engine.abc();
	}
	
}
