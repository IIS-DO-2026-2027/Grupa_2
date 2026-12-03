package state;

public class Car implements CarBehavior {
	private TurnedOffState turnedOffState;
	private TurnedOnState turnedOnState;
	private IdleState idleState;
	private MovingState movingState;
	
	public CarBehavior currentState;
	
	public Car() {
		turnedOffState = new TurnedOffState(this);
		turnedOnState = new TurnedOnState(this);
		idleState = new IdleState(this);
		movingState = new MovingState(this);
		
		currentState = turnedOffState;
	}

	@Override
	public void turnOn() {
		currentState.turnOn();
	}

	@Override
	public void turnOff() {
		currentState.turnOff();
	}

	@Override
	public void goIdle() {
		currentState.goIdle();
	}

	@Override
	public void move() {
		currentState.move();
	}

	public void setCurrentState(CarBehavior currentState) {
		this.currentState = currentState;
	}

	public TurnedOffState getTurnedOffState() {
		return turnedOffState;
	}

	public TurnedOnState getTurnedOnState() {
		return turnedOnState;
	}

	public IdleState getIdleState() {
		return idleState;
	}

	public MovingState getMovingState() {
		return movingState;
	}
	
	

	/*private State state;
	
	public void turnOn() {
		if(state.instanceOf(turnedOnState)) {
			System.out.println("Car is already turn on....");
		} else if (state.instanceOf(turnedOffState)) {
			state = turnedOnState;
			System.out.println("Car is now turned on...");
		} else if (state.instanceOf(idle)) {
			System.out.println("Car is already turn on....");
		} else if (state.instanceOf(moving)) {
			System.out.println("Car is already turn on....");
		}
	}
	
	public void turnOff() {
		if(state.instanceOf(turnedOnState)) {
			System.out.println("Car is turn off...");
		} else if (state.instanceOf(turnedOffState)) {
			System.out.println("Car is already turn off...");
		} else if (state.instanceOf(idle)) {
			System.out.println("Car is turn off...");
		} else if (state.instanceOf(moving)) {
			System.out.println("You can't do this...");
		}
	}*/
}
