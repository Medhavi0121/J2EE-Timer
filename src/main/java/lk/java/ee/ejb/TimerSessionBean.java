package lk.java.ee.ejb;

import jakarta.annotation.Resource;
import jakarta.ejb.*;
import lk.java.ee.Task;

import java.io.Serializable;
import java.util.UUID;

@Stateless
public class TimerSessionBean {

    @Resource
    private TimerService timerService;

    public Task createTimer() {
//        timerService.createTimer(10000L, 5000L, "Test Timer");

        TimerConfig timerConfig = new TimerConfig();

        String taskId = UUID.randomUUID().toString();
        Task task = new Task(taskId, "Simple Task");

        timerConfig.setInfo(task);
        timerConfig.setPersistent(true);

//        timerService.createSingleActionTimer(1000L, timerConfig);

        ScheduleExpression se = new ScheduleExpression();

        se.month("Jan-Dec");
        se.dayOfMonth("1-31");
        se.dayOfWeek("Mon-Sun");
        se.hour("11");
        se.minute("0");
        se.second("0");

        timerService.createCalendarTimer(se, timerConfig);

        return task;
    }

    @Timeout
    public void task(Timer timer) {
        System.out.println("Test timer task...");
    }

    public void cancelTimer(String taskId) {
        timerService.getAllTimers().forEach(timer -> {

            Serializable info = timer.getInfo();
            if (info instanceof Task && ((Task) info).getTaskId().equals(taskId)) {
                timer.cancel();
            }
        });
    }

    public void cancelTimer() {

    }
}
