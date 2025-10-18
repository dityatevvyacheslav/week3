public class Adapter {
    public static void main(String[] args) {
        USCurrency dollars = new USCurrency();
        System.out.println("В долларах до адаптера: " + dollars.getAmountInUSD() + "USD");

        Currency adapter = new CurrencyAdapter(dollars);
        System.out.println("В рублях после адаптера: " + adapter.getAmountInRUB() + "RUB");
        System.out.println("В евро после адаптера: " + adapter.getAmountInEUR() + "EUR");
    }
}

class USCurrency {
    public double getAmountInUSD() {
        return 100.0;
    }
}

interface Currency {
    double getAmountInRUB();

    double getAmountInEUR();
}

class CurrencyAdapter implements Currency {
    private USCurrency usCurrency;

    public CurrencyAdapter(USCurrency usCurrency) {
        this.usCurrency = usCurrency;
    }

    public double getAmountInRUB() {
        return usCurrency.getAmountInUSD() * 90.0;
    }

    public double getAmountInEUR() {
        return usCurrency.getAmountInUSD() * 0.92;
    }
}