package Payment;

public class UpiPayment extends Pay {
	public void pay(double amount) {
		System.out.println("UPI payment Sucessfully");
		System.out.println("Amount paid:"+amount);  
	}

}
