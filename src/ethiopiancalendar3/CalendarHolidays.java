package ethiopiancalendar3;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

final class CalendarHolidays {
    private CalendarHolidays() {
    }

    static Map<Integer, String> forMonth(int year, int month) {
        Map<Integer, String> holidays = new HashMap<Integer, String>();
        EthioBeal.EthioBealmain(year);
        EthioBeal feasts = new EthioBeal();
        feasts.getGena();
        feasts.getNenewMonth();
        feasts.getSekelet();
        feasts.getTinsae();

        add(holidays, month, 1, 1, AppLanguage.text("Ethiopian New Year"));
        add(holidays, month, 1, 17, AppLanguage.text("Meskel"));
        add(holidays, month, 4, feasts.getGenaDate(), AppLanguage.text("Genna (Ethiopian Christmas)"));
        add(holidays, month, 5, 11, AppLanguage.text("Timkat"));
        add(holidays, month, 6, 23, AppLanguage.text("Adwa Victory Day"));
        add(holidays, month, feasts.getSekletMonth(), feasts.getSekletDate(), AppLanguage.text("Siklet (Good Friday)"));
        add(holidays, month, feasts.getTinsaeMonth(), feasts.getTinsaeDate(), AppLanguage.text("Fasika (Easter)"));
        add(holidays, month, 8, 23, AppLanguage.text("Labour Day"));
        add(holidays, month, 8, 27, AppLanguage.text("Patriots' Victory Day"));
        add(holidays, month, 9, 20, AppLanguage.text("May 20 commemoration"));

        for (int day = 1; day <= EthiopianDate.daysInMonth(year, month); day++) {
            String marker = EthiopianDate.islamicMarker(EthiopianDate.toGregorian(year, month, day));
            String islamic = marker == null ? null : AppLanguage.text(marker);
            if (islamic != null) {
                add(holidays, day, islamic);
            }
        }
        return holidays;
    }

    private static void add(Map<Integer, String> holidays, int currentMonth, int holidayMonth,
            int holidayDay, String name) {
        if (currentMonth == holidayMonth && holidayDay > 0) {
            add(holidays, holidayDay, name);
        }
    }

    private static void add(Map<Integer, String> holidays, int day, String name) {
        String existing = holidays.get(day);
        holidays.put(day, existing == null ? name : existing + "\n" + name);
    }
}
