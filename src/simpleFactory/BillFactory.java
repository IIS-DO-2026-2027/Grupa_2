package simpleFactory;

public class BillFactory {

	public Bill createBill(String type) {
		if(type.equals("Electricity"))
			return new ElectricityBill();
		else if(type.equals("Gas"))
			return new GasBill();
		else if(type.equals("Utility"))
			return new UtilityBill();
		else
			return null;
	}
}
