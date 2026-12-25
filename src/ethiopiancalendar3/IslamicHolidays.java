package ethiopiancalendar3;

import java.time.LocalDate;

final class IslamicHolidays {
    private IslamicHolidays() {
    }

    static String summaryForEthiopianYear(int year) {
        StringBuilder summary = new StringBuilder("<html><b>")
            .append(AppLanguage.text("የእስልምና በዓላት (ግምታዊ)"))
            .append("</b><br>");
        for (int month = 1; month <= 13; month++) {
            int daysInMonth = EthiopianDate.daysInMonth(year, month);
            for (int day = 1; day <= daysInMonth; day++) {
                String holiday = EthiopianDate.islamicMarker(EthiopianDate.toGregorian(year, month, day));
                if (holiday != null) {
                    summary.append(AppLanguage.text(holiday)).append("፡ ").append(AppLanguage.monthNames()[month])
                            .append(" ").append(day).append("<br>");
                }
            }
        }
        return summary.append("</html>").toString();
    }

    static String summaryForEthiopianMonth(int year, int month) {
        StringBuilder summary = new StringBuilder();
        int daysInMonth = EthiopianDate.daysInMonth(year, month);
        for (int day = 1; day <= daysInMonth; day++) {
            String holiday = EthiopianDate.islamicMarker(EthiopianDate.toGregorian(year, month, day));
            if (holiday != null) {
                if (summary.length() > 0) {
                    summary.append('\n');
                }
                summary.append(AppLanguage.monthNames()[month]).append(' ').append(day)
                    .append("፡ ").append(AppLanguage.text(holiday));
            }
        }
        return summary.toString();
    }
}