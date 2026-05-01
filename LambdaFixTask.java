// Task 4

@FunctionalInterface
interface NumberChecker {
boolean check(int number);
// void printResult(); // Remove this - it breaks the functional interface
}

public class LambdaFixTask {
public static void main(String[] args) {

NumberChecker isEven = number -> number % 2 == 0;

System.out.println(isEven.check(10));
}
}