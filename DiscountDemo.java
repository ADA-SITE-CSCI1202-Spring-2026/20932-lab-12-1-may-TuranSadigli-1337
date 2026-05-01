// Task 3

@FunctionalInterface
interface DiscountCalculator {
double calculate(double price);
}

public class DiscountDemo {
public static void main(String[] args) {

// 10% discount lambda
DiscountCalculator tenPercentDiscount = price -> price * 0.9;

// 25% discount lambda
DiscountCalculator twentyFivePercentDiscount = price -> price * 0.75;

double price = 100;

System.out.println("Price after 10% discount: " + tenPercentDiscount.calculate(price));
System.out.println("Price after 25% discount: " + twentyFivePercentDiscount.calculate(price));
}
}