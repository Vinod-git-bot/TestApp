package Observer;

import Observable.StocksObservable;

public class EmailAlertObserverImpl implements NotificationAlertObserver {
	String emailId;
	StocksObservable observable;

	public EmailAlertObserverImpl(String emailId, StocksObservable observable) {
		this.emailId = emailId;
		this.observable = observable;
	}

	@Override
	public void update() {
		sendEmail(emailId, "Product is in stock hurry up!");
	}

	private void sendEmail(String email, String msg) {
		System.out.println("Email sent to: " + email);
		// send actual email to the end user
	}
}
