// Task 7

public class ThreadBug {
public static void main(String[] args) {

// Bug: Using run() instead of start() executes the code in the main thread
// Fix: Change run() to start()

Thread t = new Thread(() -> {
System.out.println("Running in another thread");
});

t.start(); // FIXED: Changed from t.run() to t.start()

System.out.println("Main finished");
}
}