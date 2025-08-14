package ObserverPattern.Observable;

import java.util.ArrayList;
import java.util.List;

import ObserverPattern.Observer.NotificationAlertObserver;

public class IphoneObservableImpl implements StockObservable {

    // Implementation details for IphoneObservableImpl
    // This class would typically contain methods to manage observers,
    // notify them of c hanges, and other related functionality.
public List<NotificationAlertObserver> observerList = new ArrayList<>();
public int stockCount;
    @Override
    public void add(NotificationAlertObserver observer) {
     observerList.add(observer);
        // Logic to add an observer
    }

    
    public void remove(NotificationAlertObserver observer) {
        observerList.remove(observer);
    }

    @Override
    public void notifySubscribers() {
       for(NotificationAlertObserver observer : observerList) {
            observer.update();
        }
    }

    public void setStockCount(int newStockAdded) {
        if(stockCount==0){
        notifySubscribers();
        }
        this.stockCount += newStockAdded;
    }
    
    public int getStockCount() {
        return stockCount;
    }
}
