package lk.java.ee.ejb;

import jakarta.ejb.Schedule;
import jakarta.ejb.Schedules;
import jakarta.ejb.Stateless;

@Stateless
public class AutoTimerSessionBean {

    @Schedule(second = "0", minute = "0", hour = "*")
    public void checkSystemHealth() {
        System.out.println("Checking system health...");
    }

    @Schedule(second = "0", minute = "0", hour = "0")
    public void purgeOldLogs() {
        System.out.println("Purging old logs...");
    }

    @Schedule(second = "0", minute = "0", hour = "8-17", dayOfWeek = "Mon-Fri")
    public void generateHourlyReport(){
        System.out.println("Generating hourly report...");
    }

    //    @Schedule(minute = "59", hour = "23", dayOfMonth = "Last")
    @Schedule(minute = "59", hour = "23", dayOfMonth = "-1")
    public void processMonthlyBilling(){
        System.out.println("Processing monthly billing...");
    }

    @Schedule(dayOfMonth = "Last Fri")
    public void runOnLastFriday(){
        System.out.println("Running on last Friday...");
    }

    @Schedules({
            @Schedule(dayOfWeek = "Mon-Fri", hour = "8-17"),
            @Schedule(dayOfWeek = "Sat-Sun", hour = "12-17")
    })
    public void executeTask(){
        System.out.println("Executing Task....");
    }
}
