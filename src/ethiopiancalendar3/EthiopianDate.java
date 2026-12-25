package ethiopiancalendar3;

import java.time.LocalDate;

final class EthiopianDate {
    private static final long ETHIOPIAN_EPOCH_JDN = 1724221L;
    private static final long ISLAMIC_EPOCH_JDN = 1948440L;
    private static final long UNIX_EPOCH_JDN = 2440588L;

    final int year;
    final int month;
    final int day;

    private EthiopianDate(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }

    static EthiopianDate fromGregorian(LocalDate date) {
        long jdn = date.toEpochDay() + UNIX_EPOCH_JDN;
        long days = jdn - ETHIOPIAN_EPOCH_JDN;
        int year = (int) ((4 * days + 1463) / 1461);
        long firstDay = ETHIOPIAN_EPOCH_JDN + 365L * (year - 1) + year / 4;
        int dayOfYear = (int) (jdn - firstDay);
        return new EthiopianDate(year, dayOfYear / 30 + 1, dayOfYear % 30 + 1);
    }

    static LocalDate toGregorian(int year, int month, int day) {
        if (year < 1 || month < 1 || month > 13 || day < 1 || day > daysInMonth(year, month)) {
            throw new IllegalArgumentException("Invalid Ethiopian date");
        }
        long jdn = ETHIOPIAN_EPOCH_JDN + 365L * (year - 1) + year / 4
                + 30L * (month - 1) + day - 1;
        return LocalDate.ofEpochDay(jdn - UNIX_EPOCH_JDN);
    }

    static boolean isLeapYear(int year) {
        return Math.floorMod(year, 4) == 3;
    }

    static int daysInMonth(int year, int month) {
        if (month < 1 || month > 13) {
            throw new IllegalArgumentException("Invalid Ethiopian month");
        }
        return month == 13 ? (isLeapYear(year) ? 6 : 5) : 30;
    }

    static String islamicMarker(LocalDate date) {
        long jdn = date.toEpochDay() + UNIX_EPOCH_JDN;
        long days = jdn - ISLAMIC_EPOCH_JDN;
        int hijriYear = (int) ((30 * days + 10646) / 10631);
        int hijriMonth = 1;
        for (int candidate = 2; candidate <= 12; candidate++) {
            if (islamicToJdn(hijriYear, candidate, 1) > jdn) {
                break;
            }
            hijriMonth = candidate;
        }
        int hijriDay = (int) (jdn - islamicToJdn(hijriYear, hijriMonth, 1) + 1);
        if (hijriMonth == 3 && hijriDay == 12) {
            return "መውሊድ";
        }
        if (hijriMonth == 9 && hijriDay == 1) {
            return "የረመዳን ጾም መጀመሪያ (ግምታዊ)";
        }
        if (hijriMonth == 10 && hijriDay == 1) {
            return "ዒድ አልፈጥር (ግምታዊ)";
        }
        if (hijriMonth == 12 && hijriDay == 9) {
            return "አረፋ (ግምታዊ)";
        }
        if (hijriMonth == 12 && hijriDay == 10) {
            return "ዒድ አልአድሐ (ግምታዊ)";
        }
        return null;
    }

    private static long islamicToJdn(int year, int month, int day) {
        long monthDays = (59L * (month - 1) + 1) / 2;
        return ISLAMIC_EPOCH_JDN - 1 + day + monthDays + 354L * (year - 1)
                + (3L + 11 * year) / 30;
    }
}