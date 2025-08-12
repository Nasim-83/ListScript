package PaymentGateway;

public class CallingCalss {
	
	
	public static void main(String[] args) {
		
		
		OrderProcessor orderProcessor=new OrderProcessor();
		orderProcessor.checkout(454, "hsbc");
		orderProcessor.processPayment(5757, "3287438", "hsbc");
		orderProcessor.getTaransactionStatus("Success");
	

}
}
