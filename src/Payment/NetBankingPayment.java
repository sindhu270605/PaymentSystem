package Payment;

public class NetBankingPayment extends Pay {
	public void pay(double amount) {
		System.out.println("Card Payment Sucessfully:");
		System.out.println("Amount paid:"+amount);
	}
}
