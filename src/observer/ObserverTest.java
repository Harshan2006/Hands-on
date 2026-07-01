package observer;

public class ObserverTest {

    public static void main(String[] args) {

        Stock stock = new Stock("TCS", 3500);

        StockMarket market = new StockMarket(stock);

        Observer mobile = new MobileApp();
        Observer web = new WebApp();

        market.registerObserver(mobile);
        market.registerObserver(web);

        System.out.println("Updating Price to 3600");

        market.setStockPrice(3600);

        System.out.println();

        System.out.println("Removing Web App Observer");

        market.removeObserver(web);

        System.out.println();

        System.out.println("Updating Price to 3700");

        market.setStockPrice(3700);

    }

}