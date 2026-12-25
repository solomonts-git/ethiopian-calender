/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ethiopiancalendar3;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Calendar;
import java.util.GregorianCalendar;
import javax.swing.JButton;
import javax.swing.JPanel;

/**
 *
 * @author user
 */
public class CalPanelOne extends JPanel {

    private NavigatorPanel navigatorPanel;
    private CalendarPanel calendarPanel;

    private JButton jb;
    NavigatorPanel np;
    static int month;
    static int year;
    static int date;

    public CalPanelOne() {
        GregorianCalendar gcal = new GregorianCalendar();

        int gmonth = gcal.get(Calendar.MONTH) + 1;
        int gdate = gcal.get(Calendar.DATE);
        int gyear = gcal.get(Calendar.YEAR);

        GCtoEC c1 = new GCtoEC(gmonth, gdate, gyear);
        c1.convert();

        month = c1.getEMonth();
        year = c1.getEYear();
        date = c1.getEDate();

        navigatorPanel = new NavigatorPanel(month, date, year);
        calendarPanel = new CalendarPanel(month, date, year);
        calendarPanel.setBackground(new Color(230, 190, 105));
        navigatorPanel.setBackground(new Color(230, 190, 105));

        setLayout(new BorderLayout());
        add(navigatorPanel, BorderLayout.NORTH);
        add(calendarPanel, BorderLayout.CENTER);
        navigatorPanel.priviousMonth.addActionListener(event -> changeMonth(-1));
        navigatorPanel.nextMonth.addActionListener(event -> changeMonth(1));
        navigatorPanel.priviousYear.addActionListener(event -> changeYear(-1));
        navigatorPanel.nextYear.addActionListener(event -> changeYear(1));
        setBackground(new Color(230, 190, 105));

        setPreferredSize(new Dimension(600, 450));
        setMinimumSize(new Dimension(600, 450));
        setMaximumSize(new Dimension(600, 450));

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
        refreshCalendar();
    }

    private void changeYear(int amount) {
        year += amount;
        refreshCalendar();
    }

    private void refreshCalendar() {
        remove(calendarPanel);
        calendarPanel = new CalendarPanel(month, date, year);
        calendarPanel.setBackground(new Color(230, 190, 105));
        add(calendarPanel, BorderLayout.CENTER);
        CalendarTheme.apply(calendarPanel);
        navigatorPanel.updateDate(month, year);
        revalidate();
        repaint();
        firePropertyChange("calendarDate", null, new int[]{month, year});
    }

}
