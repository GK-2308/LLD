package ObserverPattern.Observer;

import ObserverPattern.Observable.StockObservable;

public class EmailAlertObserverImpl implements NotificationAlertObserver {

    private String emailId;
    StockObservable observable;

    public EmailAlertObserverImpl(String email, StockObservable observable) {
        this.emailId = email;
        this.observable = observable;
    }

    @Override
    public void update() {
        // Logic to send an email alert
       sendEmail(emailId,"product is back in stock");
    }

    public void sendEmail(String email, String message) {
        // For example, you might use JavaMail API or any other email service here
      System.out.println("Sending email to " + email+ ": " + message);
    }
    
}
