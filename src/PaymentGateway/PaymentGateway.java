package PaymentGateway;

public interface PaymentGateway {
	
	
	Object processPayment = null;
	boolean processPayment(double amount,String cardNumber,String expiryDate);
	String getTaransactionStatus(String transaction);
	
	
	
	
	

}
