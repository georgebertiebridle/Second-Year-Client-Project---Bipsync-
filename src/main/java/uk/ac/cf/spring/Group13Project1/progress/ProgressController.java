package uk.ac.cf.spring.Group13Project1.progress;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProgressController {

    @Autowired
    private LongRunningTaskService taskService;

    @GetMapping("/startTask")
    public void startTask() {
        // Start the long-running task in a separate thread
        new Thread(() -> taskService.runLongTask()).start();
    }

    @GetMapping("/progress")
    public int getProgress() {
        return taskService.getProgress();
    }
}