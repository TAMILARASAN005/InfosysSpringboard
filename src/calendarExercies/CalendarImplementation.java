package calendarExercies;

import java.util.Calendar;

public class CalendarImplementation {
    static void main(String[] args) {
        String name="tamil";
        Calendar cal=Calendar.getInstance();
        System.out.println(cal.getTime());
        System.out.println(cal.get(Calendar.DAY_OF_WEEK));
        System.out.println(cal.get(Calendar.MONTH));
        System.out.println(cal.get(Calendar.YEAR));
        System.out.println(cal.get(Calendar.DATE));
        System.out.println(cal.get(Calendar.HOUR));
        cal.add(Calendar.MONTH,-10);
        System.out.println(cal.getTime());
        System.out.println(name.getClass());
        System.out.println(cal.getClass());
    }
}
