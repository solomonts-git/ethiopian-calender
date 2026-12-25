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
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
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
public class ECtoGCPanel extends JPanel {

    private JLabel title;
    private JLabel command;
    private JComboBox eMonth;
    private JTextField eDate;
    private JTextField eYear;
    private JLabel eCLabel;
    private JLabel toLabel;
    private JLabel gMonth;
    private JLabel gDate;
    private JLabel mnth;
    private JLabel year;
    private JLabel date;
    private JLabel gYear;
    private JLabel gCLabel;
    private JButton change;
    //  String eMonthNames[] = {" ", "Meskerem", "Tikemet", "Hidar", "Tahesas", "Tir", "Yekatit", "Megabit", "Miyaziya", "Ginbot", "Sene", "Hamele", "Nehase", "Pagume"};
    String eMonthNames[] = AppLanguage.monthNames();

    String[] gMonthNames = AppLanguage.gregorianMonthNames();
    int ethMonth = 1;
    int ethiDate = 2;
    int ethiYear = 2020;
    Font f;

    public ECtoGCPanel() {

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

        title = new JLabel(AppLanguage.text("ከኢትዮጵያ ወደ ግሪጎሪያን ቀን መለወጫ"));
        title.setFont(f);
        command = new JLabel(AppLanguage.text("የኢትዮጵያ ቀን ይምረጡ/ያስገቡ"));
        command.setFont(f);
        eMonth = new JComboBox(eMonthNames);
        eMonth.setFont(f);
        eMonth.setPreferredSize(new Dimension(240, 36));
        eDate = new JTextField(2);
        eDate.setFont(f);
        eDate.setPreferredSize(new Dimension(60, 36));
        eDate.setMargin(new Insets(7, 10, 7, 10));
        eYear = new JTextField(4);
        eYear.setFont(f);
        eYear.setPreferredSize(new Dimension(75, 36));
        eYear.setMargin(new Insets(7, 10, 7, 10));
        eCLabel = new JLabel(AppLanguage.text("ዓ.ም"));
        eCLabel.setFont(f);
        toLabel = new JLabel(AppLanguage.text("ወደ ግሪጎሪያን"));
        toLabel.setFont(f);
        gYear = new JLabel("");
        gDate = new JLabel(" ");
        gMonth = new JLabel(" ");
        gMonth.setFont(f);
        gDate.setFont(f);
        gYear.setFont(f);
        gCLabel = new JLabel("G.C");
        gCLabel.setFont(f);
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
        yearInput.add(eYear);
        yearInput.add(eCLabel);
        JPanel inputRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 4));
        inputRow.add(createInputGroup(mnth, eMonth));
        inputRow.add(createInputGroup(date, eDate));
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
        resultRow.add(gMonth);
        resultRow.add(gDate);
        resultRow.add(gYear);
        resultRow.add(gCLabel);

        // Center the converted date below its direction label.
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 4;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        add(resultRow, gbc);
        gCLabel.setVisible(false);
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
                    ethMonth = eMonth.getSelectedIndex();
                    String ethDate = eDate.getText();
                    ethiDate = Integer.parseInt(ethDate);
                    String ethYear = eYear.getText();
                    ethiYear = Integer.parseInt(ethYear);
                    if (ethMonth == 0) {
                        JOptionPane.showMessageDialog(null, AppLanguage.text("ወር ይምረጡ"), AppLanguage.text("የግቤት ስህተት"), JOptionPane.INFORMATION_MESSAGE);

                    } else if (ethMonth >= 1 && ethMonth <= 12 && ethiDate > 30) {
                        JOptionPane.showMessageDialog(null, AppLanguage.text("ከ1 እስከ 30 ቀን ያስገቡ"), AppLanguage.text("የግቤት ስህተት"), JOptionPane.INFORMATION_MESSAGE);
                    } else if (ethMonth >= 1 && ethMonth <= 12 && ethiDate < 1) {
                        JOptionPane.showMessageDialog(null, AppLanguage.text("ከ1 እስከ 30 ቀን ያስገቡ"), AppLanguage.text("የግቤት ስህተት"), JOptionPane.INFORMATION_MESSAGE);
                    } else if (ethiYear < 1 || ethiYear > 9999) {
                        JOptionPane.showMessageDialog(null, AppLanguage.text("ከ1 እስከ 9999 ያለ ትክክለኛ ዓመት ያስገቡ"), AppLanguage.text("የግቤት ስህተት"), JOptionPane.INFORMATION_MESSAGE);
                    } else if (ethiDate < 1 || ethiDate > EthiopianDate.daysInMonth(ethiYear, ethMonth)) {
                        JOptionPane.showMessageDialog(null, AppLanguage.text("ከ1 እስከ") + " " + EthiopianDate.daysInMonth(ethiYear, ethMonth), AppLanguage.text("የግቤት ስህተት"), JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        ECtoGC ec = new ECtoGC();
                        ec.ECtoGCmain(ethiDate, ethMonth, ethiYear);
                        int grMonth = ec.getGmonth();
                        int grDate = ec.getGDate();
                        int grYear = ec.getGYear();

                        gMonth.setText(gMonthNames[grMonth] + "");
                        gDate.setText(grDate + "");
                        gYear.setText(grYear + "");
                        gCLabel.setVisible(true);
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
        setBackground(Color.WHITE);

    }

    private JPanel createInputGroup(JLabel label, java.awt.Component input) {
        JPanel group = new JPanel(new BorderLayout(0, 4));
        label.setHorizontalAlignment(JLabel.CENTER);
        group.add(label, BorderLayout.NORTH);
        group.add(input, BorderLayout.CENTER);
        return group;
    }

}
