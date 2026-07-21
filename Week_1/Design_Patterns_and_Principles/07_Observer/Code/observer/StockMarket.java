package observer;

import java.util.ArrayList;
import java.util.List;

public class StockMarket {

    private List<Observer> observers = new ArrayList<>();

    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    public void notifyObservers(Stock stock) {

        for (Observer observer : observers) {

            observer.update(stock.getStockName(), stock.getPrice());

        }

    }

}