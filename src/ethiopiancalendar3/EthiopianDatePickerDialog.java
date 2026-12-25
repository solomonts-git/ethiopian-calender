package ethiopiancalendar3;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dialog;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Window;
import java.time.LocalDate;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;

final class EthiopianDatePickerDialog extends JDialog {
    private static final Font ETHIOPIC_FONT = new Font("Nyala", Font.PLAIN, 16);
    private static final String[] WEEKDAYS_AMHARIC = {"ሰኞ", "ማክሰኞ", "ረቡዕ", "ሐሙስ", "ዓርብ", "ቅዳሜ", "እሁድ"};

    private int year;
    private int month;
    private LocalDate selectedDate;
    private final JLabel monthLabel = new JLabel();
    private final JPanel dayGrid = new JPanel(new GridLayout(7, 7, 4, 4));

    static LocalDate choose(Window owner, LocalDate initialDate) {
        EthiopianDate initial = EthiopianDate.fromGregorian(initialDate);
        EthiopianDatePickerDialog dialog = new EthiopianDatePickerDialog(owner, initial);
        dialog.setLocationRelativeTo(owner);
        dialog.setVisible(true);
        return dialog.selectedDate;
    }

    private EthiopianDatePickerDialog(Window owner, EthiopianDate initial) {
        super(owner, AppLanguage.text("የኢትዮጵያ ቀን ይምረጡ"), Dialog.ModalityType.APPLICATION_MODAL);
        year = initial.year;
        month = initial.month;
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JButton previous = new JButton("‹");
        JButton next = new JButton("›");
        previous.setFont(ETHIOPIC_FONT);
        next.setFont(ETHIOPIC_FONT);
        monthLabel.setFont(new Font("Nyala", Font.BOLD, 18));
        JPanel monthControls = new JPanel(new BorderLayout());
        monthControls.add(previous, BorderLayout.WEST);
        monthControls.add(monthLabel, BorderLayout.CENTER);
        monthControls.add(next, BorderLayout.EAST);
        monthLabel.setHorizontalAlignment(JLabel.CENTER);
        previous.addActionListener(event -> changeMonth(-1));
        next.addActionListener(event -> changeMonth(1));
        add(monthControls, BorderLayout.NORTH);
        add(dayGrid, BorderLayout.CENTER);

        JButton cancel = new JButton(AppLanguage.text("Cancel"));
        cancel.setFont(ETHIOPIC_FONT);
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.TRAILING));
        footer.add(cancel);
        cancel.addActionListener(event -> dispose());
        add(footer, BorderLayout.SOUTH);

        setPreferredSize(new Dimension(390, 355));
        renderMonth();
        pack();
    }

    private void changeMonth(int amount) {
        month += amount;
        if (month < 1) {
            month = 13;
            year--;
        } else if (month > 13) {
            month = 1;
            year++;
        }
        if (year < 1) {
            year = 1;
            month = 1;
        }
        renderMonth();
    }

    private void renderMonth() {
        monthLabel.setText(AppLanguage.monthNames()[month] + " " + year + " " + AppLanguage.ethiopianEraLabel());
        dayGrid.removeAll();
        for (String weekday : AppLanguage.weekdayNames()) {
            JLabel label = new JLabel(weekday, JLabel.CENTER);
            label.setFont(ETHIOPIC_FONT);
            dayGrid.add(label);
        }

        int firstDayOffset = (EthiopianDate.toGregorian(year, month, 1).getDayOfWeek().getValue() + 6) % 7;
        int numberOfDays = EthiopianDate.daysInMonth(year, month);
        for (int cell = 0; cell < 42; cell++) {
            int day = cell - firstDayOffset + 1;
            if (day < 1 || day > numberOfDays) {
                dayGrid.add(new JLabel());
                continue;
            }
            final int selectedDay = day;
            JButton dayButton = new JButton(Integer.toString(day));
            dayButton.setFont(ETHIOPIC_FONT);
            dayButton.addActionListener(event -> {
                selectedDate = EthiopianDate.toGregorian(year, month, selectedDay);
                dispose();
            });
            dayGrid.add(dayButton);
        }
        dayGrid.revalidate();
        dayGrid.repaint();
    }
}