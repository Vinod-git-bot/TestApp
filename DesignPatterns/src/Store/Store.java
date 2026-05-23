package Store;

import Observable.IphoneObservableImpl;
import Observable.StocksObservable;
import Observer.EmailAlertObserverImpl;
import Observer.MobileAlertObserverImpl;
import Observer.NotificationAlertObserver;

public class Store {
	public static void main(String[] args) {
		StocksObservable iphoneStocksObservable = new IphoneObservableImpl();

		NotificationAlertObserver obeserver1 = new EmailAlertObserverImpl("vinodtak9822@gmail.com",
				iphoneStocksObservable);
		NotificationAlertObserver obeserver2 = new EmailAlertObserverImpl("vinodkt9822@gmail.com",
				iphoneStocksObservable);
		NotificationAlertObserver obeserver3 = new MobileAlertObserverImpl("@Vinod", iphoneStocksObservable);

		iphoneStocksObservable.add(obeserver1);
		iphoneStocksObservable.add(obeserver2);
		iphoneStocksObservable.add(obeserver3);

		iphoneStocksObservable.setStockCount(10);
	}
}
