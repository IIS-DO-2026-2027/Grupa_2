package strategy;

public class TestStrategy {

	public static void main(String[] args) {
		double amount = 100;
		
		ShoppingCart studentCart = new ShoppingCart(new StudentDiscount());
		ShoppingCart pensionersCart = new ShoppingCart(new PensionersDiscount());
		
		System.out.println("Cena za studente je: " + studentCart.calculateTotal(amount));
		System.out.println("Cena za penzionere je: " + pensionersCart.calculateTotal(amount));
		
		//ObjectOutputStream - klasa u jeziku Java koja omogućava pisanje objekata u tok podataka (stream) - .bin
		//ObjectInputStream
		
		//BuffredWriter - klasa u jeziku Java koja omogućava pisanja podataka u tok podataka (stream) - .txt
		//BuffredReader
	}

}
