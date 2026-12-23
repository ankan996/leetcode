package BasicDSA.ExecutorFramework;

import java.util.concurrent.Callable;

public class CallableTask implements Callable {

    /**
     * Computes a result, or throws an exception if unable to do so.
     *
     * @return computed result
     * @throws Exception if unable to compute a result
     */
    @Override
    public Object call() throws Exception {
        Thread.sleep(2000);
        return null;
    }
}
