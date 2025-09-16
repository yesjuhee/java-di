package quest;

import java.io.InputStream;
import java.util.Properties;

public class ExchangeRateSupportFactory {

    private static final ExchangeRateSupportFactory INSTANCE = new ExchangeRateSupportFactory();
    private final Properties properties;
    private final ExchangeRateProvider exchangeRateProvider;
    private final ExchangeRateRenderer exchangeRateRenderer;

    private ExchangeRateSupportFactory() {
        this.properties = new Properties();
        try {
            // resource 디렉터리에서 exchange-rate.properties 파일을 InputStream 객체로 가져온다.
            final InputStream resourceAsStream = this.getClass().getResourceAsStream("/exchange-rate.properties");

            // 불러온 파일을 properties 객체에 저장한다.
            properties.load(resourceAsStream);

            // exchange-rate.properties 파일에서 provider.class와 renderer.class 값을 가져온다.
            // providerClass, rendererClass의 값은 객체로 만들 클래스 이름이다.
            final String providerClass = properties.getProperty("provider.class");
            final String rendererClass = properties.getProperty("renderer.class");

            // 클래스 이름으로 ExchangeRateProvider와 ExchangeRateRenderer 객체를 생성한다.
            this.exchangeRateProvider = (ExchangeRateProvider) Class.forName(providerClass)
                    .getDeclaredConstructor()
                    .newInstance();
            this.exchangeRateRenderer = (ExchangeRateRenderer) Class.forName(rendererClass)
                    .getDeclaredConstructor()
                    .newInstance();

            // 객체를 연결한다.
            exchangeRateRenderer.setExchangeRateProvider(exchangeRateProvider);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static ExchangeRateSupportFactory getInstance() {
        return INSTANCE;
    }

    public ExchangeRateRenderer getExchangeRateRenderer() {
        return exchangeRateRenderer;
    }
}
