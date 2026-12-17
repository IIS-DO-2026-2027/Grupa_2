package simpleFactory;

public class TestSimpleFactory {

	public static void main(String[] args) {
		BillFactory factory = new BillFactory();
		BillManager billManager = new BillManager(factory);
		
		billManager.processBill("Utility");

	}

}
