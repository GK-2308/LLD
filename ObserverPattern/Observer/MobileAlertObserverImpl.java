package ObserverPattern.Observer;

import ObserverPattern.Observable.StockObservable;

public class MobileAlertObserverImpl implements NotificationAlertObserver {

    private String userName;
    StockObservable observable;

    public MobileAlertObserverImpl(String userName, StockObservable observable) {
        this.userName = userName;
        this.observable=observable;
    }

    @Override
    public void update() {
        // Logic to send an alert to the mobile number
        sendMsgOnMobile(userName, "product is back in stock");
    }

    public void sendMsgOnMobile(String userName, String message) {
        // Logic to send a message to the mobile number
        System.out.println("Sending message to " + userName + ": " + message);
       
    }
    
}
