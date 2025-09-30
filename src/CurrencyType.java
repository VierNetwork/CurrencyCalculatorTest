public enum CurrencyType {
    USD("USD"),
    EUR("EUR"),
    RUB("RUB");

    private String currency;

    CurrencyType(String title) {}

    private String getCurrency() {
        return currency;
    }

    public CurrencyType whatIsCurrency(String currency) {
        currency = currency.toUpperCase();
        return CurrencyType.valueOf(currency);
    }

}
