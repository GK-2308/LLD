package ObserverPattern;

import ObserverPattern.Observable.IphoneObservableImpl;
import ObserverPattern.Observable.StockObservable;
import ObserverPattern.Observer.EmailAlertObserverImpl;
import ObserverPattern.Observer.MobileAlertObserverImpl;
import ObserverPattern.Observer.NotificationAlertObserver;

public class Store {
    public static void main(String[] args) {
        StockObservable iPhoneStockObservable=new IphoneObservableImpl();
        NotificationAlertObserver observer1 =new EmailAlertObserverImpl("abc1@gmail.com", iPhoneStockObservable);
        NotificationAlertObserver observer2 =new EmailAlertObserverImpl("abc2@gmail.com", iPhoneStockObservable);
        NotificationAlertObserver observer3 =new MobileAlertObserverImpl("abc_username", iPhoneStockObservable);

        iPhoneStockObservable.add(observer1);
        iPhoneStockObservable.add(observer2);
        iPhoneStockObservable.add(observer3);
        iPhoneStockObservable.setStockCount(10);
    }
}
