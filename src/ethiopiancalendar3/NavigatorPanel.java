/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ethiopiancalendar3;

//import static ethiopiancalendar2.CalendarPanel.month;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 *
 * @author user
 */
public class NavigatorPanel extends JPanel {// implements ActionListener

    protected JButton priviousYear;
    protected JButton priviousMonth;
    public JLabel currentDate;
    protected JButton nextMonth;
    protected JButton nextYear;
    Font f;
    //   String eMonthNames[] = {" ", "Meskerem", "Tikemet", "Hidar", "Tahesas", "Tir", "Yekatit", "Megabit", "Miyaziya", "Ginbot", "Sene", "Hamele", "Nehase", "Pagume"};
    String eMonthNames[];

    int mnth, dat, yer;

    public NavigatorPanel(int month, int date, int year) {
        f = new Font("Nyala", Font.BOLD, 18);
        eMonthNames = AppLanguage.monthNames();
        mnth = month;
        yer = year;
        dat = date;

        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 4));
        setPreferredSize(new Dimension(500, 40));
        setMinimumSize(new Dimension(500, 40));
        setMaximumSize(new Dimension(500, 40));

        priviousYear = new JButton("«");
        priviousMonth = new JButton("‹");
        nextMonth = new JButton("›");
        nextYear = new JButton("»");
        priviousYear.setToolTipText(AppLanguage.text("Previous year"));
        priviousMonth.setToolTipText(AppLanguage.text("Previous month"));
        nextMonth.setToolTipText(AppLanguage.text("Next month"));
        nextYear.setToolTipText(AppLanguage.text("Next year"));
        currentDate = new JLabel();
        currentDate.setFont(f);
        add(priviousYear);
        add(priviousMonth);
        add(currentDate);
        add(nextMonth);
        add(nextYear);
        updateDate(month, year);
    }

    void updateDate(int month, int year) {
        mnth = month;
        yer = year;
        currentDate.setText(eMonthNames[month] + " " + year + " " + AppLanguage.ethiopianEraLabel());
    }

    public NavigatorPanel() {
        this(CalendarPanel.getMonth(), CalendarPanel.getDate(), CalendarPanel.getYear());

    }

}
