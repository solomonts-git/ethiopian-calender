/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ethiopiancalendar3;

import java.awt.Color;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 *
 * @author user
 */
public class ECalMainFrame extends JFrame {

    private TitlePanel titlePanel;
    private CenterPanel centerPanel;
    private TabbedPanel tabbedPanel;

    int x, y;

    public ECalMainFrame() {
        setPreferredSize(new Dimension(815, 620));
        setMinimumSize(new Dimension(815, 610));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setUndecorated(true);
        java.net.URL appIcon = getClass().getResource("images/EthioCalendar.png");
        if (appIcon != null) {
            setIconImage(new ImageIcon(appIcon).getImage());
        }
        setContentPane(createContent());
        addWindowStateListener(event -> titlePanel.updateMaximizeButton(
            (event.getNewState() & Frame.MAXIMIZED_BOTH) == Frame.MAXIMIZED_BOTH));
        CalendarTheme.apply(this);
        setVisible(true);
        setLocationRelativeTo(null);
    }

    void refreshLanguage() {
        int selectedTab = tabbedPanel.getSelectedTabIndex();
        JPanel content = createContent();
        tabbedPanel.setSelectedTabIndex(selectedTab);
        setContentPane(content);
        CalendarTheme.apply(this);
        revalidate();
        repaint();
    }

    private JPanel createContent() {
        JPanel content = new JPanel(new GridBagLayout());

        titlePanel = new TitlePanel();
        centerPanel = new CenterPanel();
        tabbedPanel = new TabbedPanel();

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.weightx = 1;
        gbc.weighty = 0;

        // ROW 1 FOR TITLE BAR
        gbc.gridx = 0;//column
        gbc.gridy = 0;//row
        gbc.fill = GridBagConstraints.BOTH;
        // gbc.anchor = GridBagConstraints.LINE_END;
        // gbc.insets = new Insets(0, 0, 0, 0);
        titlePanel.putClientProperty("calendar.header", Boolean.TRUE);
        titlePanel.setPreferredSize(new Dimension(800, 30));
        content.add(titlePanel, gbc);

        // ROW 2 FOR LABELS 
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 1;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.BOTH;
        centerPanel.setPreferredSize(new Dimension(800, 76));
        content.add(centerPanel, gbc);

        // ROW 3  FOR TABBED PANE
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(0, 0, 0, 0);
        content.add(tabbedPanel, gbc);

        titlePanel.addMouseMotionListener(new MouseAdapter() {

            @Override
            public void mouseDragged(MouseEvent evt) {
                int xx = evt.getXOnScreen();
                int yy = evt.getYOnScreen();
                setLocation(xx - x, yy - y);
            }

            @Override
            public void mousePressed(MouseEvent evt) {
                x = evt.getX();
                y = evt.getY();
            }

        });
        return content;
    }

}
