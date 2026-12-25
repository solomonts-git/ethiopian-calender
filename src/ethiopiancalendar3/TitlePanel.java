/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ethiopiancalendar3;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 *
 * @author user
 */
public class TitlePanel extends JPanel {

    private JButton closeButton;
    private JLabel titleLabel;
    private JButton minimizeButton;
    private JButton maximizeButton;
    int x, y;
    
    public TitlePanel() {

        setLayout(new BorderLayout());
        Font f=new Font("Nyala",Font.BOLD,18);
        titleLabel = new JLabel(AppLanguage.text("የኢትዮጵያ ቀን መቁጠሪያ"));
        titleLabel.setFont(f);
        closeButton = new JButton();
        add(titleLabel, BorderLayout.WEST);
        JPanel windowControls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 0));
        windowControls.setOpaque(false);
        minimizeButton = new JButton();
        minimizeButton.setToolTipText(AppLanguage.text("Minimize"));
        configureWindowButton(minimizeButton);
        minimizeButton.addActionListener(event -> {
            java.awt.Window window = SwingUtilities.getWindowAncestor(TitlePanel.this);
            if (window instanceof Frame) {
                ((Frame) window).setState(Frame.ICONIFIED);
            }
        });
        maximizeButton = new JButton();
        maximizeButton.setToolTipText(AppLanguage.text("Maximize or restore"));
        configureWindowButton(maximizeButton);
        maximizeButton.addActionListener(event -> {
            java.awt.Window window = SwingUtilities.getWindowAncestor(TitlePanel.this);
            if (window instanceof Frame) {
                Frame frame = (Frame) window;
                boolean maximized = (frame.getExtendedState() & Frame.MAXIMIZED_BOTH) == Frame.MAXIMIZED_BOTH;
                frame.setExtendedState(maximized ? Frame.NORMAL : Frame.MAXIMIZED_BOTH);
            }
        });
        minimizeButton.setIcon(new WindowControlIcon(WindowControlIcon.MINIMIZE));
        updateMaximizeButton(false);
        closeButton.setToolTipText(AppLanguage.text("Close"));
        closeButton.putClientProperty("calendar.role", "close-control");
        configureWindowButton(closeButton);
        closeButton.setIcon(new WindowControlIcon(WindowControlIcon.CLOSE));
        closeButton.addActionListener(event -> System.exit(0));
        windowControls.add(minimizeButton);
        windowControls.add(maximizeButton);
        windowControls.add(closeButton);
        add(windowControls, BorderLayout.EAST);
        setPreferredSize(new Dimension(800, 30));

    }

    private void configureWindowButton(JButton button) {
        button.setFocusable(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(true);
        button.setOpaque(true);
        button.setRolloverEnabled(true);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(36, 28));
        button.setFont(new Font("Dialog", Font.BOLD, 17));
        if (!"close-control".equals(button.getClientProperty("calendar.role"))) {
            button.putClientProperty("calendar.role", "title-control");
        }
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent event) {
                boolean close = "close-control".equals(button.getClientProperty("calendar.role"));
                button.setBackground(close ? new Color(150, 20, 30) : CalendarTheme.getSelected().today);
                button.setForeground(close ? Color.WHITE : CalendarTheme.getSelected().todayText);
            }

            @Override
            public void mouseExited(MouseEvent event) {
                boolean close = "close-control".equals(button.getClientProperty("calendar.role"));
                button.setBackground(close ? new Color(190, 35, 45) : CalendarTheme.getSelected().header);
                button.setForeground(close ? Color.WHITE : CalendarTheme.getSelected().headerText);
            }
        });
    }

    void updateMaximizeButton(boolean maximized) {
        maximizeButton.setIcon(new WindowControlIcon(maximized
                ? WindowControlIcon.RESTORE : WindowControlIcon.MAXIMIZE));
        maximizeButton.setToolTipText(AppLanguage.text(maximized ? "Restore" : "Maximize"));
    }

    private static final class WindowControlIcon implements Icon {
        private static final int MINIMIZE = 0;
        private static final int MAXIMIZE = 1;
        private static final int RESTORE = 2;
        private static final int CLOSE = 3;
        private final int type;

        private WindowControlIcon(int type) {
            this.type = type;
        }

        @Override
        public void paintIcon(java.awt.Component component, Graphics graphics, int x, int y) {
            Graphics2D drawing = (Graphics2D) graphics.create();
            drawing.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            drawing.setColor(component.getForeground());
            if (type == MINIMIZE) {
                drawing.drawLine(x + 4, y + 10, x + 13, y + 10);
            } else if (type == MAXIMIZE) {
                drawing.drawRect(x + 3, y + 3, 11, 11);
            } else if (type == RESTORE) {
                drawing.drawRect(x + 5, y + 3, 9, 9);
                drawing.drawRect(x + 2, y + 6, 9, 9);
            } else {
                drawing.drawLine(x + 4, y + 4, x + 13, y + 13);
                drawing.drawLine(x + 13, y + 4, x + 4, y + 13);
            }
            drawing.dispose();
        }

        @Override
        public int getIconWidth() {
            return 18;
        }

        @Override
        public int getIconHeight() {
            return 18;
        }
    }

}
