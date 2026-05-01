public class LoopThread extends Thread {
    private long loadMs;

    LoopThread(long loadMs) {
        this.loadMs = loadMs;
    }

    @Override
    public void run() {
        int getMinutes = (int) (loadMs / 1000) / 60;
        byte seconds = 60;
        int minutesShown = getMinutes - 1;
        for (int i = 0; i < (getMinutes * 60); i++) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.err.println("Поток был прерван: " + e.getMessage());
            }
            System.out.print("\r" + minutesShown + " мин. " + --seconds + " сек.");
            if (seconds == 0) {
                --minutesShown;
                seconds = 60;
            }
        }
    }
}