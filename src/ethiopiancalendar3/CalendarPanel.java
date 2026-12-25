package ethiopiancalendar3;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JPanel;

public class CalendarPanel extends JPanel {
    private static final String[] ETHIOPIC_NUMBERS = {" ", "፩", "፪", "፫", "፬", "፭", "፮", "፯", "፰", "፱", "፲", "፲፩", "፲፪", "፲፫", "፲፬", "፲፭", "፲፮", "፲፯", "፲፰", "፲፱", "፳", "፳፩", "፳፪", "፳፫", "፳፬", "፳፭", "፳፮", "፳፯", "፳፰", "፳፱", "፴"};

    static int year;
    static int month;
    static int date;
    private final Font dayFont = new Font("Nyala", Font.BOLD, 12);
    private final Font dateFont = new Font("Nyala", Font.PLAIN, 12);

    public CalendarPanel(int month, int date, int year) {
        CalendarPanel.month = month;
        CalendarPanel.date = date;
        CalendarPanel.year = year;
        setLayout(new GridLayout(7, 7, 3, 3));
        setPreferredSize(new Dimension(500, 410));
        setMinimumSize(new Dimension(500, 410));
        setMaximumSize(new Dimension(500, 410));
        renderCalendar();
    }

    private void renderCalendar() {
        for (String dayName : AppLanguage.weekdayNames()) {
            JButton header = new JButton(dayName);
            header.setFont(dayFont);
            header.putClientProperty("calendar.role", "header");
            header.setFocusPainted(false);
            add(header);
        }

        int firstWeekday = (EthiopianDate.toGregorian(year, month, 1).getDayOfWeek().getValue() + 6) % 7;
        int daysInMonth = EthiopianDate.daysInMonth(year, month);
        Map<Integer, String> holidays = CalendarHolidays.forMonth(year, month);
        EthiopianDate today = EthiopianDate.fromGregorian(LocalDate.now());
        for (int cell = 0; cell < 42; cell++) {
            int day = cell - firstWeekday + 1;
            JButton button = new JButton(" ");
            button.setFont(dateFont);
            button.setFocusPainted(false);
            button.setBorderPainted(false);
            button.setOpaque(true);
            if (day >= 1 && day <= daysInMonth) {
                String holiday = holidays.get(day);
                button.setText("<html><center><span style='font-size:14pt'>" + ETHIOPIC_NUMBERS[day]
                        + "</span><br><span style='font-size:11pt'>" + day + "</span></center></html>");
                if (holiday != null) {
                    button.putClientProperty("calendar.role", "holiday");
                    button.setToolTipText(AppLanguage.text(holiday));
                } else if (today.year == year && today.month == month && today.day == day) {
                    button.putClientProperty("calendar.role", "today");
                } else if (cell % 7 == 6) {
                    button.putClientProperty("calendar.role", "weekend");
                }
            }
            add(button);
        }
        CalendarTheme.apply(this);
    }

    static void setMonth(int month) {
        CalendarPanel.month = month;
    }

    static void setDate(int date) {
        CalendarPanel.date = date;
    }

    static void setYear(int year) {
        CalendarPanel.year = year;
    }

    protected static int getMonth() {
        return month;
    }

    protected static int getDate() {
        return date;
    }

    protected static int getYear() {
        return year;
    }

    protected static int getAmetAlem() {
        return year + 5500;
    }

    protected static String zemenWengelawi() {
        switch (Math.floorMod(year + 5500, 4)) {
            case 0:
                return "ዘመነ ዮሃንስ";
            case 1:
                return "ዘመነ ማቲዎስ";
            case 2:
                return "ዘመነ ማርቆስ";
            default:
                return "ዘመነ ሉቃስ";
        }
    }
}
