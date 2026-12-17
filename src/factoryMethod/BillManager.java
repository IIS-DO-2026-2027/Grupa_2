package factoryMethod;

import simpleFactory.Bill;

public abstract class BillManager {
	Bill bill;
	
	public abstract Bill createBill(String type);
	
	public void calculatedBill(String type) {
		bill = createBill(type);
		bill.pay();
	}

}
