// Task 9

public class CounterRaceCondition {

static int counter = 0;
static final Object lock = new Object(); // Add a lock object

public static void main(String[] args) throws InterruptedException {

Thread t1 = new Thread(() -> {
for (int i = 0; i < 1000; i++) {
synchronized(lock) { // Add synchronization
counter++;
}
}
});

Thread t2 = new Thread(() -> {
for (int i = 0; i < 1000; i++) {
synchronized(lock) { // Add synchronization
counter++;
}
}
});

t1.start();
t2.start();

t1.join();
t2.join();

System.out.println("Counter: " + counter); // This will always be 2000
}
}