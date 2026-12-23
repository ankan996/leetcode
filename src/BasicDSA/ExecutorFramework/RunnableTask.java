package BasicDSA.ExecutorFramework;

public class RunnableTask implements Runnable {
    /**
     * Runs this operation.
     */
    @Override
    public void run() {
        try{
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
