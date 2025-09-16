package quest;

public class Main {

    public static void main(String[] args) {
        final ExchangeRateSupportFactory factory = ExchangeRateSupportFactory.getInstance();
        final ExchangeRateRenderer renderer = factory.getExchangeRateRenderer();
        renderer.render();
    }
}
