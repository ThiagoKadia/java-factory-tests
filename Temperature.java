public class Temperature {
    private final double temperatureInCelsius;

    // Private so only factories are used
    private Temperature(double temperatureInCelsius) {
        this.temperatureInCelsius = temperatureInCelsius;
    }

    public static Temperature fromCelsius(double celsius) {
        return new Temperature(celsius);
    }

    public static Temperature fromFahrenheit(double fahrenheit) {
        return new Temperature((fahrenheit - 32) / 1.8);
    }

    public static Temperature fromKelvin(double kelvin) {
        return new Temperature(kelvin - 273.15);
    }

    public double toCelsius() {
        return temperatureInCelsius;
    }

    public double toFahrenheit() {
        return (temperatureInCelsius * 1.8) + 32;
    }

    public double toKelvin() {
        return temperatureInCelsius + 273.15;
    }

    @Override
    public String toString() {
        return String.format("%.2f °C", temperatureInCelsius);
    }
}
