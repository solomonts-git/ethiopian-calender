/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ethiopiancalendar3;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.concurrent.ThreadLocalRandom;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;

/**
 *
 * @author user
 */
public class CalPanelTwo extends JPanel {
    private static final String[] ETHIOPIAN_PHOTOS = {
        "images/dejen.jpg", "images/denkel.jpg", "images/photo.jpg",
        "images/ethiopia_gheralta.jpg", "images/ethiopia_blue_nile.jpg",
        "images/ethiopia_sanetti.jpg", "images/ethiopia_korem.jpg",
        "images/ethiopia_axum.jpg", "images/ethiopia_lalibela.jpg",
        "images/ethiopia_bale.jpg", "images/ethiopia_tigray.jpg",
        "images/ethiopia_bishoftu.jpg", "images/ethiopia_konso.jpg"
    };
    private static final String LAUNCH_PHOTO = ETHIOPIAN_PHOTOS[
        ThreadLocalRandom.current().nextInt(ETHIOPIAN_PHOTOS.length)];

    private JPanel monthlyHolyDays;
    private JPanel picPanel;
    private JLabel currentMonth;
    private JLabel picLabel;
    private JTextPane txtArea;
    int month, year;
    Font f;
    String ethioMonth[];

    public CalPanelTwo() {

        f = new Font("Nyala", Font.PLAIN, 16);
        ethioMonth = AppLanguage.monthNames();
        month = CalendarPanel.month;
        year = CalendarPanel.year;
        monthlyHolyDays = new JPanel();
        picPanel = new JPanel(new BorderLayout());
        currentMonth = new JLabel();
        picLabel = new JLabel();
        txtArea = new JTextPane();

        txtArea.setFont(f);
        txtArea.setEditable(false);

        currentMonth.setFont(f);
        currentMonth.setHorizontalAlignment(JLabel.CENTER);

        currentMonth.setText(AppLanguage.text("የወሩ በዓላት") + ": " + ethioMonth[month]);
        // take tinsae & seklet from ethio Beal then find ethiopain constant beals

        EthioBeal eb = new EthioBeal();
        EthioBeal.EthioBealmain(year);

        int genaDate = eb.getGenaDate();
        int sekletMonth = eb.getSekletMonth();
        int sekletDate = eb.getSekletDate();
        int tinsaeDate = eb.getTinsaeDate();
        int tinsaeMonth = eb.getTinsaeMonth();

        setLayout(new GridLayout(2, 1, 0, 8));
        setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));
        monthlyHolyDays.setBorder(BorderFactory.createEtchedBorder());
        monthlyHolyDays.setLayout(new BorderLayout());
        monthlyHolyDays.add(currentMonth, BorderLayout.NORTH);
        monthlyHolyDays.add(new JScrollPane(txtArea), BorderLayout.CENTER);
        picPanel.setBorder(BorderFactory.createEtchedBorder());
        picLabel.setHorizontalAlignment(JLabel.CENTER);
        picPanel.add(picLabel, BorderLayout.CENTER);
        add(monthlyHolyDays);
        add(picPanel);

        picLabel.setIcon(loadPhoto(LAUNCH_PHOTO));

        if (month == 1) {
            txtArea.setText("መስከረም 1 እንቁጣሽ\nመስከረም 17 መስቀል");

        }
        if (month == 4) {
            txtArea.setText("ታህሳስ " + genaDate + "የእየሱስ ክርስቶስ ልደት ገና");
        }
        if (month == 5) {
            txtArea.setText("ጥር 11 ጥምቀት");
        }
        if (month == 5) {
            txtArea.setText("ጥር 11 ጥምቀት");
        }
        if (month == 6) {
            txtArea.setText("የካቲት 23 የአድዋ ድል በአል");
        }
        if ((month == sekletMonth) && (month == tinsaeMonth) && (month == 8)) {
            txtArea.setText(" የ" + ethioMonth[month] + " " + sekletDate + " ስቅለት" + "\n" + " የ" + ethioMonth[month] + " " + tinsaeDate + " ትንሳኤ" + "  ሚያዚያ 23 የሰራተኞች ቀን\nሚያዚያ 27 የኢትዮጵያ አርበኞች ቀን");
        }
        if ((month == sekletMonth) && (month == tinsaeMonth)) {
            txtArea.setText(" የ" + ethioMonth[month] + " " + sekletDate + " ስቅለት" + "\n" + " የ" + ethioMonth[month] + " " + tinsaeDate + " ትንሳኤ");
        }
        if (month == sekletMonth) {
            txtArea.setText(" የ" + ethioMonth[month] + " " + sekletDate + " ስቅለት");
        }
        if (month == tinsaeMonth) {
            txtArea.setText(" የ" + ethioMonth[month] + " " + tinsaeDate + " ትንሳኤ");
        }
        if (month == 8) {
            txtArea.setText(" ሚያዚያ 23 የሰራተኞች ቀን\nሚያዚያ 27 የኢትዮጵያ አርበኞች ቀን");
        }
        String islamicHolidays = IslamicHolidays.summaryForEthiopianMonth(year, month);
        if (!islamicHolidays.isEmpty()) {
            if (txtArea.getDocument().getLength() > 0) {
                txtArea.setText(txtArea.getText() + "\n\n");
            }
            txtArea.setText(txtArea.getText() + "የእስልምና በዓላት\n" + islamicHolidays);
        }
        SimpleAttributeSet centeredText = new SimpleAttributeSet();
        StyleConstants.setAlignment(centeredText, StyleConstants.ALIGN_CENTER);
        txtArea.getStyledDocument().setParagraphAttributes(0,
                txtArea.getDocument().getLength(), centeredText, false);

        setPreferredSize(new Dimension(300, 450));
        setMinimumSize(new Dimension(250, 350));

    }

    private static ImageIcon loadPhoto(String resourcePath) {
        java.net.URL resource = CalPanelTwo.class.getResource(resourcePath);
        if (resource == null) {
            return new ImageIcon();
        }
        try {
            BufferedImage source = ImageIO.read(resource);
            double targetRatio = 4.0 / 3.0;
            int cropWidth = source.getWidth();
            int cropHeight = source.getHeight();
            if ((double) cropWidth / cropHeight > targetRatio) {
                cropWidth = (int) (cropHeight * targetRatio);
            } else {
                cropHeight = (int) (cropWidth / targetRatio);
            }
            int cropX = (source.getWidth() - cropWidth) / 2;
            int cropY = (source.getHeight() - cropHeight) / 2;
            BufferedImage photo = new BufferedImage(300, 225, BufferedImage.TYPE_INT_RGB);
            Graphics2D graphics = photo.createGraphics();
            graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            graphics.drawImage(source, 0, 0, 300, 225, cropX, cropY,
                    cropX + cropWidth, cropY + cropHeight, null);
            graphics.dispose();
            return new ImageIcon(photo);
        } catch (IOException exception) {
            return new ImageIcon(resource);
        }
    }

}
