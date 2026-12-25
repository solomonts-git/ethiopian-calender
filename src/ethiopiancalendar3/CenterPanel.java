/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ethiopiancalendar3;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Calendar;
import java.util.GregorianCalendar;
import javax.swing.ButtonGroup;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.SwingUtilities;

/**
 *
 * @author user
 */
public class CenterPanel extends JPanel {

    private JLabel zemenLabel;
    private JLabel eYearLabel;
    private JLabel gYearLabel;
    private JLabel leftImage;
    private JLabel rightImage;
    private JLabel settings;
    private ImageIcon settingsIcon;
    int mnth, yer, dat;
    private JLabel help;
    private JLabel about;
    Font f;
    //String eMonthNames[] = {"", "Meskerem", "Tikemet", "Hidar", "Tahesas", "Tir", "Yekatit", "Megabit", "Miyaziya", "Ginbot", "Sene", "Hamele", "Nehase", "Pagume"};
    String[] eMonthNames;
    String[] gMonthNames;

    public CenterPanel() {

        setBorder(BorderFactory.createEtchedBorder());
        f = new Font("Nyala", Font.PLAIN, 16);
        eMonthNames = AppLanguage.monthNames();
        gMonthNames = AppLanguage.gregorianMonthNames();
        GregorianCalendar gcal = new GregorianCalendar();

        int gmonth = gcal.get(Calendar.MONTH) + 1;
        int gdate = gcal.get(Calendar.DATE);
        int gyear = gcal.get(Calendar.YEAR);

        GCtoEC c1 = new GCtoEC(gmonth, gdate, gyear);
        c1.convert();

        mnth = c1.getEMonth();
        yer = c1.getEYear();
        dat = c1.getEDate();

        help = new JLabel(AppLanguage.text("የአጠቃቀም እርዳታ"));
        help.setFont(f);
        about = new JLabel(AppLanguage.text("ስለ ሶፍትዌሩ"));
        about.setFont(f);

        help.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent evt) {
                
                
                Helper helper = new Helper();
                helper.setVisible(true);
                helper.pack();
                helper.setResizable(false);
                helper.setLocationRelativeTo(null);
                helper.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            }
        });

        about.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent evt) {
                JOptionPane.showMessageDialog(null, aboutText(), AppLanguage.text("About"), JOptionPane.INFORMATION_MESSAGE);
            }
        });

        zemenLabel = new JLabel(CalendarPanel.zemenWengelawi() + "  ");
        zemenLabel.setFont(f);
        zemenLabel.setHorizontalAlignment(JLabel.CENTER);
        eYearLabel = new JLabel(eMonthNames[mnth] + " " + dat + ", " + yer + "  " + AppLanguage.ethiopianEraLabel());
        eYearLabel.setFont(f);
        eYearLabel.setHorizontalAlignment(JLabel.CENTER);
        gYearLabel = new JLabel(gMonthNames[gmonth] + " " + gdate + ", " + gyear + "  G.C");
        gYearLabel.setFont(f);
        gYearLabel.setHorizontalAlignment(JLabel.CENTER);
        
        settings = new JLabel();

        ImageIcon suppliedSettingsImage = new ImageIcon(getClass().getResource("images/image.png"));
        Image scaledSettingsImage = suppliedSettingsImage.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
        settingsIcon = new ImageIcon(scaledSettingsImage);
        settings.setIcon(settingsIcon);
        settings.setToolTipText(AppLanguage.text("Settings and color scheme"));
        settings.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        settings.setOpaque(false);
        settings.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));

        JPopupMenu settingsMenu = new JPopupMenu();
        JMenu languageMenu = new JMenu(AppLanguage.text("Language"));
        languageMenu.setFont(f);
        ButtonGroup languageGroup = new ButtonGroup();
        for (AppLanguage.Language language : AppLanguage.Language.values()) {
            JRadioButtonMenuItem item = new JRadioButtonMenuItem(
                AppLanguage.languageName(language), AppLanguage.getSelected() == language);
            item.setFont(f);
            languageGroup.add(item);
            languageMenu.add(item);
            item.addActionListener(event -> switchLanguage(language));
        }
        settingsMenu.add(languageMenu);
        settingsMenu.addSeparator();
        JMenu themes = new JMenu(AppLanguage.text("Color scheme"));
        themes.setFont(f);
        ButtonGroup themeGroup = new ButtonGroup();
        for (CalendarTheme.Palette palette : CalendarTheme.Palette.values()) {
            JRadioButtonMenuItem item = new JRadioButtonMenuItem(AppLanguage.text(palette.toString()),
                    CalendarTheme.getSelected() == palette);
                item.setFont(f);
            themeGroup.add(item);
            themes.add(item);
            item.addActionListener(event -> {
                CalendarTheme.setSelected(palette);
                Window window = SwingUtilities.getWindowAncestor(CenterPanel.this);
                CalendarTheme.apply(window == null ? CenterPanel.this : window);
            });
        }
        settingsMenu.add(themes);
        settingsMenu.addSeparator();
        JMenuItem helpItem = new JMenuItem(AppLanguage.text("Help"));
        helpItem.setFont(f);
        helpItem.addActionListener(event -> {
            Helper helper = new Helper();
            helper.setVisible(true);
            helper.pack();
            helper.setResizable(false);
            helper.setLocationRelativeTo(null);
            helper.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        });
        JMenuItem aboutItem = new JMenuItem(AppLanguage.text("About"));
        aboutItem.setFont(f);
        aboutItem.addActionListener(event -> JOptionPane.showMessageDialog(null,
            aboutText(), AppLanguage.text("About"), JOptionPane.INFORMATION_MESSAGE));
        settingsMenu.add(helpItem);
        settingsMenu.add(aboutItem);

        settings.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                settingsMenu.show(settings, 0, settings.getHeight());
            }
        });

        setPreferredSize(new Dimension(815, 76));
        setMinimumSize(new Dimension(0, 76));
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.weightx = 1;
        gbc.weighty = 1;

        // ROW 1 FOR LABELS  column 2
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(2, 0, 2, 0);
        add(zemenLabel, gbc);

        // ROW 2 FOR LABELS column 2
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(2, 0, 2, 0);
        add(eYearLabel, gbc);

        // ROW 3  FOR TABBED PANE column 2
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(2, 0, 2, 0);
        add(gYearLabel, gbc);

        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.gridheight = 3;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        add(settings, gbc);

    }

    JLabel getSettingsControl() {
        return settings;
    }

    private String aboutText() {
        return AppLanguage.text("Ethiopian Calendar") + "\n"
                + AppLanguage.text("Version 1.0.1") + "\nNABIYOT SOFTWARE PLC.\n"
                + java.time.LocalDate.now() + " G.C.";
    }

    private void switchLanguage(AppLanguage.Language language) {
        if (language == AppLanguage.getSelected()) {
            return;
        }
        AppLanguage.setSelected(language);
        Window window = SwingUtilities.getWindowAncestor(CenterPanel.this);
        if (window != null) {
            window.dispose();
        }
        SwingUtilities.invokeLater(ECalMainFrame::new);
    }

}
