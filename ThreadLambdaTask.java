// Task 5

public class ThreadLambdaTask {
    public static void main(String[] args) {
        Thread thread = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Thread: " + i);
            }
        });
        thread.start();
    }
}