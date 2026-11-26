package observer3;

public class TestObserver3 {

	public static void main(String[] args) {
		NationalBank bank = new NationalBank();
		ExchangeOffice exchangeOffice = new ExchangeOffice();
		
		bank.addLister(exchangeOffice);
		
		bank.setEurPrice(117.45);
		bank.setUsdPrice(105.56);

	}

}
