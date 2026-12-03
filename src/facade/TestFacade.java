package facade;

public class TestFacade {

	public static void main(String[] args) {
		Car car = new Car();

		CarFacade carFacade1 = new CarFacade(car, 12, "key1");
		CarFacade carFacade2 = new CarFacade(car, 1234, "key123");
		
		System.out.println(carFacade1.startTheCar());
		System.out.println(carFacade2.startTheCar());

	}

}
