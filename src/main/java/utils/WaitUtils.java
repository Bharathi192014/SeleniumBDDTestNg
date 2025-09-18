package utils;
public class WaitUtils {

    /**
     * Simple sleep utility.
     * Use only when explicit wait is not possible.
     */
    public static void sleep(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Sleep was interrupted", e);
        }
    }
}
