/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ethiopiancalendar3;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author user
 */
public class UserRequestedHoly extends JPanel {

    private JLabel zemenMelewochalbl;
    private JLabel zemenMelewochadate;
    private JLabel meskllbl;
    private JLabel meskeldate;
    private JLabel timketlbl;
    private JLabel timketdate;
    private JLabel nenewlbl;
    private JLabel nenewdate;
    private JLabel kudadelbl;
    private JLabel kudadedate;
    private JLabel debrezeyitlbl;
    private JLabel debrezeyitdate;
    private JLabel hosaenalbl;
    private JLabel hosaenadate;
    private JLabel sekletlbl;
    private JLabel sekletdate;
    private JLabel nebiyatlbl;
    private JLabel nebiyatdate;
    private JLabel genalbl;
    private JLabel genadate;
    private JLabel tinsaelbl;
    private JLabel tinsaedate;
    private JLabel rekebekahenatlbl;
    private JLabel rekebekahenatdate;
    private JLabel ergetlbl;
    private JLabel ergetdate;
    private JLabel peraklitoslbl;
    private JLabel peraklitosdate;
    private JLabel tsomehawariatlbl;
    private JLabel tsomehawariatdate;
    private JLabel tsomedihenetlbl;
    private JLabel tsomedihenetdate;
    private final JLabel title;
    private JTextField userEnteredyear;
    private JButton showButton;
    private final JLabel showCommand;
    private JLabel filsetalbl;
    private JLabel filsetadate;
    private JLabel islamicHolidays;
    Font f;

    public UserRequestedHoly() {

        f = new Font("Nyala", Font.PLAIN, 16);

        userEnteredyear = new JTextField(4);
        userEnteredyear.setMargin(new Insets(7, 10, 7, 10));
        userEnteredyear.setPreferredSize(new Dimension(120, 38));
        userEnteredyear.setFont(f);
        showButton = new JButton(AppLanguage.text("አሳይ"));
        showButton.setMargin(new Insets(7, 18, 7, 18));
        showButton.setFont(f);
        showCommand = new JLabel(AppLanguage.text("የኢትዮጵያ ዓ.ም አስገብተው አሳይ የሚለውን ጠቅ ያድርጉ ").replace("ዓ.ም", AppLanguage.ethiopianEraLabel()));
        showCommand.setFont(f);
        title = new JLabel(AppLanguage.text("በዓላትና አጽዋማት"));
        title.setFont(f);
        zemenMelewochalbl = new JLabel(AppLanguage.text("ዘመን መለወጫ: "));
        zemenMelewochalbl.setFont(f);
        zemenMelewochadate = new JLabel();
        zemenMelewochadate.setFont(f);
        meskllbl = new JLabel(AppLanguage.text("መስቀል: "));
        meskllbl.setFont(f);
        meskeldate = new JLabel();
        meskeldate.setFont(f);
        timketlbl = new JLabel(AppLanguage.text("ጥምቀት: "));
        timketlbl.setFont(f);
        timketdate = new JLabel();
        timketdate.setFont(f);
        nebiyatlbl = new JLabel(AppLanguage.text("ጾመ ነቢያት/የገና ጾም: "));
        nebiyatlbl.setFont(f);
        nebiyatdate = new JLabel();
        nebiyatdate.setFont(f);
        genalbl = new JLabel(AppLanguage.text("ገና: "));
        genalbl.setFont(f);
        genadate = new JLabel();
        genadate.setFont(f);
        nenewlbl = new JLabel(AppLanguage.text("ነነዌ ጾም : "));
        nenewlbl.setFont(f);
        nenewdate = new JLabel();
        nenewdate.setFont(f);
        kudadelbl = new JLabel(AppLanguage.text("አብይ ጾም: "));
        kudadelbl.setFont(f);
        kudadedate = new JLabel();
        kudadedate.setFont(f);
        debrezeyitlbl = new JLabel(AppLanguage.text("ደብረ ዘይት: "));
        debrezeyitlbl.setFont(f);
        debrezeyitdate = new JLabel();
        debrezeyitdate.setFont(f);
        hosaenalbl = new JLabel(AppLanguage.text("ሆሳእና: "));
        hosaenalbl.setFont(f);
        hosaenadate = new JLabel();
        hosaenadate.setFont(f);
        sekletlbl = new JLabel(AppLanguage.text("ስቅለት: "));
        sekletlbl.setFont(f);
        sekletdate = new JLabel();
        sekletdate.setFont(f);

        tinsaelbl = new JLabel(AppLanguage.text("ትንሳኤ: "));
        tinsaelbl.setFont(f);
        tinsaedate = new JLabel();
        tinsaedate.setFont(f);
        rekebekahenatlbl = new JLabel(AppLanguage.text("እርከበ ካህናት: "));
        rekebekahenatlbl.setFont(f);
        rekebekahenatdate = new JLabel();
        rekebekahenatdate.setFont(f);
        ergetlbl = new JLabel(AppLanguage.text("እርገት: "));
        ergetlbl.setFont(f);
        ergetdate = new JLabel();
        ergetdate.setFont(f);
        peraklitoslbl = new JLabel(AppLanguage.text("ጰራቅሊጦስ: "));
        peraklitoslbl.setFont(f);
        peraklitosdate = new JLabel();
        peraklitosdate.setFont(f);
        tsomehawariatlbl = new JLabel(AppLanguage.text("ጾመ ሐዋርያት: "));
        tsomehawariatlbl.setFont(f);
        tsomehawariatdate = new JLabel();
        tsomehawariatdate.setFont(f);
        tsomedihenetlbl = new JLabel(AppLanguage.text("ጾመ ድኅነት: "));
        tsomedihenetlbl.setFont(f);
        tsomedihenetdate = new JLabel();
        tsomedihenetdate.setFont(f);
        filsetalbl = new JLabel(AppLanguage.text("ጾመ ፍልሰታ: "));
        filsetalbl.setFont(f);
        filsetadate = new JLabel();
        filsetadate.setFont(f);
        islamicHolidays = new JLabel();
        islamicHolidays.setFont(f);
        islamicHolidays.setHorizontalAlignment(JLabel.CENTER);

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.weightx = 1;
        gbc.weighty = 1;

        // row 2 column 1 
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        add(title, gbc);

        // row 3 column 1
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        add(showCommand, gbc);

        JPanel yearEntry = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        yearEntry.setOpaque(false);
        yearEntry.add(userEnteredyear);
        yearEntry.add(showButton);

        // Center the year field and action together below the instructions.
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        add(yearEntry, gbc);
        userEnteredyear.setBackground(new Color(230, 190, 105));
        showButton.setBackground(new Color(182, 87, 35));

        // row 5 column 1
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_END;
        add(zemenMelewochalbl, gbc);

        // row 5 column 2
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_START;
        add(zemenMelewochadate, gbc);

        // row 6 column 1
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_END;
        add(meskllbl, gbc);

        // row 6 column 2
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_START;
        add(meskeldate, gbc);

        // row 7 column 1
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_END;
        add(nebiyatlbl, gbc);

        // row 7 column 2
        gbc.gridx = 1;
        gbc.gridy = 6;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_START;
        add(nebiyatdate, gbc);

        // row 8 column 1
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_END;
        add(genalbl, gbc);

        // row 8 column 2
        gbc.gridx = 1;
        gbc.gridy = 7;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_START;
        add(genadate, gbc);

        // row 9 column 1
        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_END;
        add(timketlbl, gbc);

        // row 9 column 2
        gbc.gridx = 1;
        gbc.gridy = 8;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_START;
        add(timketdate, gbc);

        // row 10 column 1
        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_END;
        add(nenewlbl, gbc);

        // row 10 column 2
        gbc.gridx = 1;
        gbc.gridy = 9;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_START;
        add(nenewdate, gbc);

        // row 11 column 1
        gbc.gridx = 0;
        gbc.gridy = 10;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_END;
        add(kudadelbl, gbc);

        // row 11 column 2
        gbc.gridx = 1;
        gbc.gridy = 10;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_START;
        add(kudadedate, gbc);

        // row 12 column 1
        gbc.gridx = 0;
        gbc.gridy = 11;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_END;
        add(debrezeyitlbl, gbc);

        // row 12 column 2
        gbc.gridx = 1;
        gbc.gridy = 11;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_START;
        add(debrezeyitdate, gbc);

        // row 13 column 1
        gbc.gridx = 0;
        gbc.gridy = 12;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_END;
        add(hosaenalbl, gbc);

        // row 13 column 2
        gbc.gridx = 1;
        gbc.gridy = 12;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_START;
        add(hosaenadate, gbc);

        // row 14 column 1
        gbc.gridx = 0;
        gbc.gridy = 13;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_END;
        add(sekletlbl, gbc);

        // row 14 column 2
        gbc.gridx = 1;
        gbc.gridy = 13;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_START;
        add(sekletdate, gbc);

        // row 15 column 1
        gbc.gridx = 0;
        gbc.gridy = 14;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_END;
        add(tinsaelbl, gbc);

        // row 15 column 2
        gbc.gridx = 1;
        gbc.gridy = 14;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_START;
        add(tinsaedate, gbc);

        // row 16 column 1
        gbc.gridx = 0;
        gbc.gridy = 15;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_END;
        add(rekebekahenatlbl, gbc);

        // row 16 column 2
        gbc.gridx = 1;
        gbc.gridy = 15;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_START;
        add(rekebekahenatdate, gbc);

        // row 17 column 1
        gbc.gridx = 0;
        gbc.gridy = 16;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_END;
        add(ergetlbl, gbc);

        // row 17 column 2
        gbc.gridx = 1;
        gbc.gridy = 16;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_START;
        add(ergetdate, gbc);

        // row 18 column 1
        gbc.gridx = 0;
        gbc.gridy = 17;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_END;
        add(peraklitoslbl, gbc);

        // row 18 column 2
        gbc.gridx = 1;
        gbc.gridy = 17;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_START;
        add(peraklitosdate, gbc);

        // row 19 column 1
        gbc.gridx = 0;
        gbc.gridy = 18;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_END;
        add(tsomehawariatlbl, gbc);

        // row 19 column 2
        gbc.gridx = 1;
        gbc.gridy = 18;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_START;
        add(tsomehawariatdate, gbc);

        // row 20 column 1
        gbc.gridx = 0;
        gbc.gridy = 19;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_END;
        add(tsomedihenetlbl, gbc);

        // row 20 column 2
        gbc.gridx = 1;
        gbc.gridy = 19;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_START;
        add(tsomedihenetdate, gbc);

        // row 21 column 1
        gbc.gridx = 0;
        gbc.gridy = 20;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_END;
        add(filsetalbl, gbc);

        // row 21 column 2
        gbc.gridx = 1;
        gbc.gridy = 20;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.FIRST_LINE_START;
        add(filsetadate, gbc);

        gbc.gridx = 0;
        gbc.gridy = 21;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(8, 8, 8, 8);
        add(islamicHolidays, gbc);

        showButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    String uyear = userEnteredyear.getText();
                    int usrYear = Integer.parseInt(uyear);
                    if (usrYear < 1 || usrYear > 9992) {

                        JOptionPane.showMessageDialog(null, AppLanguage.text("ከ1 እስከ 9992 ያለ ዓመት ያስገቡ"), AppLanguage.text("የግቤት ስህተት"), JOptionPane.INFORMATION_MESSAGE);

                    } else if (uyear.equals(" ")) {

                        JOptionPane.showMessageDialog(null, AppLanguage.text("ዓመት ያስገቡ"), AppLanguage.text("የግቤት ስህተት"), JOptionPane.INFORMATION_MESSAGE);

                    } else {
                        title.setText(AppLanguage.yearFeastsTitle(usrYear));
                        EthioBeal eb = new EthioBeal();
                        EthioBeal.EthioBealmain(usrYear);

                        zemenMelewochadate.setText(eb.getZemenMelewocha());
                        meskeldate.setText(eb.getMeskel());
                        nebiyatdate.setText(eb.TsomeNebiyat());
                        genadate.setText(eb.getGena());
                        timketdate.setText(eb.getTimket());
                        nenewdate.setText(eb.getNenewStart() + " " + usrYear);
                        kudadedate.setText(eb.getKudadeStart() + " " + usrYear);
                        debrezeyitdate.setText(eb.getDebreZeyitStart() + " " + usrYear);
                        hosaenadate.setText(eb.getHosaena() + " " + usrYear);
                        sekletdate.setText(eb.getSekelet() + " " + usrYear);
                        tinsaedate.setText(eb.getTinsae() + " " + usrYear);
                        rekebekahenatdate.setText(eb.getRekebeKahinat() + " " + usrYear);
                        ergetdate.setText(eb.getErget() + " " + usrYear);
                        peraklitosdate.setText(eb.getPeraklitos() + " " + usrYear);
                        tsomedihenetdate.setText(eb.getTsomeDihinet() + " " + usrYear);
                        tsomehawariatdate.setText(eb.getTsomeHawariat() + " " + usrYear);
                        filsetadate.setText(eb.getTsomeFilseta());
                        islamicHolidays.setText(IslamicHolidays.summaryForEthiopianYear(usrYear));
                    }

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, AppLanguage.text("ትክክለኛ እሴት ያስገቡ"), AppLanguage.text("ስህተት"), JOptionPane.INFORMATION_MESSAGE);

                }

            }
        });

        setBorder(BorderFactory.createEtchedBorder());

        setPreferredSize(new Dimension(800, 620));
        // setBackground(new Color(230,190,105));
    }

}
