package Observable;

import Observer.NotificationAlertObserver;
import java.util.*;

public class IphoneObservableImpl implements StocksObservable {
	public List<NotificationAlertObserver> observerList;
	public int stockCount;

	public IphoneObservableImpl() {
		this.observerList = new ArrayList<>();
		this.stockCount = 0;
	}

	@Override
	public void add(NotificationAlertObserver notificationAlertObserver) {
		observerList.add(notificationAlertObserver);
	}

	@Override
	public void remove(NotificationAlertObserver notificationAlertObserver) {
		observerList.remove(notificationAlertObserver);
	}

	@Override
	public void notifySubscribers() {
		for (NotificationAlertObserver observer : observerList) {
			observer.update();
		}
	}

	@Override
	public void setStockCount(int newStockAdded) {
		if (stockCount == 0) {
			notifySubscribers();
		}
		stockCount += newStockAdded;
	}

	@Override
	public int getStockCount() {
		return stockCount;
	}

}
