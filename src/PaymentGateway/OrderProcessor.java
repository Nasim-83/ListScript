package PaymentGateway;

public class OrderProcessor extends StripeGateway {
	
	private PaymentGateway paymentGateway=null;
	
	
	public OrderProcessor (PaymentGateway gateway ) {
		this.paymentGateway=gateway;
	}

	
	
	public OrderProcessor() {
		// TODO Auto-generated constructor stub
	}



	public void checkout(double totalAmount,String cardInfo)
	{
		if(paymentGateway.processPayment !=null)
		{
			System.out.println("payment successful!");
		}
		else
		{
			System.out.println("payment failed");
		}
	}
}
