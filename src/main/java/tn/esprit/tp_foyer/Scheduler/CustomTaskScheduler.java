package tn.esprit.tp_foyer.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class CustomTaskScheduler {

    @Scheduled(cron = "*/15 * 8-11 * * MON-FRI")
    public void scheduleTaskEvery15Seconds() {
        System.out.println("Job exécuté toutes les 15 secondes entre 8h et 12h du lundi au vendredi.");
    }

    @Scheduled(cron = "0 */10 9-17 * * MON-FRI")
    public void scheduleTaskEvery10Minutes() {
        System.out.println("Job exécuté toutes les 10 minutes entre 9h et 17h50 du lundi au vendredi.");
    }

    @Scheduled(cron = "0 15 8 * * MON")
    public void scheduleTaskMondayMorning() {
        System.out.println("Job exécuté chaque lundi à 8h15.");
    }

    @Scheduled(cron = "0 45 17 * * MON")
    public void scheduleTaskMondayEvening() {
        System.out.println("Job exécuté chaque lundi à 17h45.");
    }
}