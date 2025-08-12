package PaymentGateway;

public class StripeGateway implements PaymentGateway {

	@Override
	public boolean processPayment(double amount, String cardNumber, String expiryDate) {
		System.out.println("Processing payment via stripe");
		return true;
	}

	@Override
	public String getTaransactionStatus(String transaction) {
		System.out.println("Getting stripe transaction status for:"+ transaction);
		return "Success";
	}
	
	
	

}
