package builder1;

public class SeafoodPizzaBuilder implements PizzaBuilder {
	private Pizza pizza = new Pizza();

	@Override
	public void putDough() {
		pizza.setDough("Klasično");
	}

	@Override
	public void putSauce() {
		pizza.setSauce("Paradajz sos");
	}

	@Override
	public void putCheese() {
		pizza.setCheese("Mozzarella");
	}

	@Override
	public void putMeat() {
		pizza.setMeat("Škampi");;
	}

	@Override
	public Pizza getPizza() {
		return this.pizza;
	}

}
