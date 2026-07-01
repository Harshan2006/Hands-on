package observer;

import java.util.ArrayList;
import java.util.List;

public class StockMarket {

    private List<Observer> observers = new ArrayList<>();
    private Stock stock;

    public StockMarket(Stock stock) {
        this.stock = stock;
    }

    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void setStockPrice(double price) {
        stock.setPrice(price);
        notifyObservers();
    }

    private void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(stock.getStockName(), stock.getPrice());
        }
    }
}