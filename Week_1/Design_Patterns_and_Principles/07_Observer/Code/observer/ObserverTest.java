package observer;

public class ObserverTest {

    public static void main(String[] args) {

        StockMarket stockMarket = new StockMarket();

        stockMarket.registerObserver(new MobileApp());

        stockMarket.registerObserver(new WebApp());

        Stock stock = new Stock("TCS", 3500);

        stockMarket.notifyObservers(stock);

    }

}