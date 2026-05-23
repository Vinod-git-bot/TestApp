package Observer;

import Observable.StocksObservable;

public class MobileAlertObserverImpl implements NotificationAlertObserver {
	String userName;
	StocksObservable observable;

	public MobileAlertObserverImpl(String userName, StocksObservable observable) {
		this.userName = userName;
		this.observable = observable;
	}

	@Override
	public void update() {
		sendMessageOnMobile(userName, "Product is in stock hurry up!");
	}

	private void sendMessageOnMobile(String userName, String msg) {
		System.out.println("Message sent to: " + userName);
		// send actual message to the end user
	}
}
