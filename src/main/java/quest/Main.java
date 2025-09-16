package quest;

public class Main {

    public static void main(String[] args) {
        final ExchangeRateProvider provider = new StandardInputExchangeRateProvider();
        final ExchangeRateRenderer renderer = new StandardOutputExchangeRateRenderer();
        renderer.setExchangeRateProvider(provider);
        renderer.render();
    }
}
