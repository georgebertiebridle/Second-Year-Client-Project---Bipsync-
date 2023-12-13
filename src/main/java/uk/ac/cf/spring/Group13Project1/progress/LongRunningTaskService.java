package uk.ac.cf.spring.Group13Project1.progress;

import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicInteger;

@Service
public class LongRunningTaskService {

    private AtomicInteger progress = new AtomicInteger(0);

    public int getProgress() {
        return progress.get();
    }

    public void runLongTask() {
        int totalSteps = 100;
        for (int i = 0; i < totalSteps; i++) {
            // Perform a step of the long-running task
            // Update progress
            progress.set((i + 1) * 100 / totalSteps);

            // Simulate a delay to mimic a real long-running task
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
