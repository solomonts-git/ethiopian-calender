package ethiopiancalendar3;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.GregorianCalendar;

public class GCtoEC {
    private int gm;
    private int gd;
    private int gy;
    private static int eDate;
    private static int eMonth;
    private static int eYear;
    static boolean leap;
    static boolean leap_cross;

    GCtoEC() {
    }

    GCtoEC(int gm, int gd, int gy) {
        this.gm = gm;
        this.gd = gd;
        this.gy = gy;
    }

    void setGMonth(int month) {
        gm = month;
    }

    int getGMonth() {
        return gm;
    }

    void setGDate(int date) {
        gd = date;
    }

    int getGDate() {
        return gd;
    }

    void setYear(int year) {
        gy = year;
    }

    int getGYear() {
        return gy;
    }

    void convert() {
        try {
            EthiopianDate converted = EthiopianDate.fromGregorian(LocalDate.of(gy, gm, gd));
            eDate = converted.day;
            eMonth = converted.month;
            eYear = converted.year;
            GregorianCalendar calendar = new GregorianCalendar();
            leap = calendar.isLeapYear(gy);
            leap_cross = calendar.isLeapYear(gy + 1);
        } catch (DateTimeException ex) {
            throw new IllegalArgumentException("Invalid Gregorian date", ex);
        }
    }

    public int getEMonth() {
        return eMonth;
    }

    public int getEDate() {
        return eDate;
    }

    public int getEYear() {
        return eYear;
    }

    public static void GCtoECmain(int date, int month, int year) {
        GCtoEC converter = new GCtoEC(month, date, year);
        converter.convert();
    }
}
