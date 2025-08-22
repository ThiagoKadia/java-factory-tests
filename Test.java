public class Test {
	public static void main(String[] args) {
        Temperature t1 = Temperature.fromCelsius(100);
        Temperature t2 = Temperature.fromFahrenheit(212);
        Temperature t3 = Temperature.fromKelvin(0);
        System.out.println("Temperature from Celsius: " + t1);
        System.out.println("Temperature from Fahrenheit: " + t2);
        System.out.println("Temperature in Celsius: " + t3);
	}
}
