/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ethiopiancalendar3;

import java.awt.Color;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.GregorianCalendar;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author user
 */
public class GCtoECPanel extends JPanel {

    private JLabel title;
    private JLabel command;
    private JComboBox gMonth;
    private JTextField gDate;
    private JTextField gYear;
    private JLabel gCLabel;
    private JLabel toLabel;
    private JLabel eMonth;
    private JLabel eDate;
    private JLabel eYear;
    private JLabel mnth;
    private JLabel date;
    private JLabel year;
    private JLabel eCLabel;
    private JButton change;
    // String eMonthNames[] = {" ", "Meskerem", "Tikemet", "Hidar", "Tahesas", "Tir", "Yekatit", "Megabit", "Miyaziya", "Ginbot", "Sene", "Hamele", "Nehase", "Pagume"};
    String eMonthNames[] = AppLanguage.monthNames();

    String[] gMonthNames = AppLanguage.gregorianMonthNames();
    int gMonthNoDate[] = {0, 31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    int lgMonthNoDate[] = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    int grMonth, grigDate, grigYear;
    Font f;

    public GCtoECPanel() {

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        f = new Font("Nyala", Font.PLAIN, 16);
        gbc.insets = new Insets(5, 8, 5, 8);
        mnth = new JLabel(AppLanguage.text("ወር"));
        mnth.setFont(f);
        year = new JLabel(AppLanguage.text("ዓመት"));
        year.setFont(f);
        date = new JLabel(AppLanguage.text("ቀን"));
        date.setFont(f);

        title = new JLabel(AppLanguage.text("ከግሪጎሪያን ወደ ኢትዮጵያ ቀን መለወጫ"));
        title.setFont(f);
        command = new JLabel(AppLanguage.text("የግሪጎሪያን ቀን ይምረጡ/ያስገቡ"));
        command.setFont(f);
        gMonth = new JComboBox(gMonthNames);
        gMonth.setFont(f);
        gMonth.setPreferredSize(new Dimension(145, 36));
        gDate = new JTextField(2);
        gDate.setFont(f);
        gDate.setPreferredSize(new Dimension(60, 36));
        gDate.setMargin(new Insets(7, 10, 7, 10));
        gYear = new JTextField(4);
        gYear.setFont(f);
        gYear.setPreferredSize(new Dimension(75, 36));
        gYear.setMargin(new Insets(7, 10, 7, 10));
        eCLabel = new JLabel(AppLanguage.text("ዓ.ም"));
        eCLabel.setFont(f);
        toLabel = new JLabel(AppLanguage.text("ወደ ኢትዮጵያ"));
        toLabel.setFont(f);
        eMonth = new JLabel(" ");
        eMonth.setFont(f);
        eDate = new JLabel(" ");
        eDate.setFont(f);
        eYear = new JLabel(" ");
        eYear.setFont(f);
        gCLabel = new JLabel("G.C");
        gCLabel.setFont(f);
        eCLabel.setFont(f);
        change = new JButton(AppLanguage.text("ይለውጡ"));
        change.setFont(f);

        gbc.weightx = 0.25;
        gbc.weighty = 0.25;

        // row 0 
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        add(title, gbc);

        // row 2 column 1-4
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 4;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        add(command, gbc);

        JPanel yearInput = new JPanel(new FlowLayout(FlowLayout.LEADING, 4, 0));
        yearInput.add(gYear);
        yearInput.add(gCLabel);
        JPanel inputRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 4));
        inputRow.add(createInputGroup(mnth, gMonth));
        inputRow.add(createInputGroup(date, gDate));
        inputRow.add(createInputGroup(year, yearInput));
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 4;
        gbc.gridheight = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        add(inputRow, gbc);

        // row 5 column1- 4
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 4;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        add(toLabel, gbc);

        JPanel resultRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 4));
        resultRow.add(eMonth);
        resultRow.add(eDate);
        resultRow.add(eYear);
        resultRow.add(eCLabel);

        // Center the converted date below its direction label.
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 4;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        add(resultRow, gbc);
        eCLabel.setVisible(false);
        // Keep the conversion action centered beneath the result.
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 4;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        add(change, gbc);

        change.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {
                    // check the number limits of the text field & index of combobox

                    grMonth = gMonth.getSelectedIndex();

                    String grDate = gDate.getText();
                    grigDate = Integer.parseInt(grDate);
                    String grYear = gYear.getText();
                    grigYear = Integer.parseInt(grYear);

                    GregorianCalendar gcal = new GregorianCalendar();

                    boolean checkleap = gcal.isLeapYear(grigYear);

                    if (grMonth == 0) {
                        JOptionPane.showMessageDialog(null, AppLanguage.text("ወር ይምረጡ"), AppLanguage.text("የግቤት ስህተት"), JOptionPane.INFORMATION_MESSAGE);

                    } else if ((grMonth >= 1 && grMonth <= 12 && checkleap) && (grigDate > lgMonthNoDate[grMonth] || grigDate < 1)) {

                        JOptionPane.showMessageDialog(null, AppLanguage.text("ከ1 እስከ") + " " + lgMonthNoDate[grMonth], AppLanguage.text("የግቤት ስህተት"), JOptionPane.INFORMATION_MESSAGE);

                    } else if ((grMonth >= 1 && grMonth <= 12 && !checkleap) && (grigDate > gMonthNoDate[grMonth] || grigDate < 1)) {

                        JOptionPane.showMessageDialog(null, AppLanguage.text("ከ1 እስከ") + " " + gMonthNoDate[grMonth], AppLanguage.text("የግቤት ስህተት"), JOptionPane.INFORMATION_MESSAGE);

                    } else if (grigYear < 1 || grigYear > 9991) {
                        JOptionPane.showMessageDialog(null, AppLanguage.text("ከ1 እስከ 9999 ያለ ትክክለኛ ዓመት ያስገቡ"), AppLanguage.text("የግቤት ስህተት"), JOptionPane.INFORMATION_MESSAGE);
                    } else {

                        GCtoEC gc = new GCtoEC();
                        gc.GCtoECmain(grigDate, grMonth, grigYear);
                        int ethMonth = gc.getEMonth();
                        int ethiDate = gc.getEDate();
                        int ethiYear = gc.getEYear();

                        eMonth.setText(eMonthNames[ethMonth] + "");
                        eDate.setText(ethiDate + "");
                        eYear.setText(ethiYear + "");
                        eCLabel.setVisible(true);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, AppLanguage.text("ትክክለኛ እሴት ያስገቡ"), AppLanguage.text("የግቤት ስህተት"), JOptionPane.INFORMATION_MESSAGE);

                }

            }
        });

        setBorder(BorderFactory.createEtchedBorder());
        setPreferredSize(new Dimension(395, 450));
        setMinimumSize(new Dimension(395, 450));
        setMaximumSize(new Dimension(395, 450));

        setBackground(Color.white);
    }

    private JPanel createInputGroup(JLabel label, java.awt.Component input) {
        JPanel group = new JPanel(new BorderLayout(0, 4));
        label.setHorizontalAlignment(JLabel.CENTER);
        group.add(label, BorderLayout.NORTH);
        group.add(input, BorderLayout.CENTER);
        return group;
    }

}
