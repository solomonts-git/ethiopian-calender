package ethiopiancalendar3;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import javax.swing.AbstractButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.text.JTextComponent;

final class CalendarTheme {
    enum Palette {
        CLASSIC("Classic", new Color(238, 241, 232), new Color(255, 255, 252),
                new Color(47, 78, 64), Color.WHITE, new Color(185, 49, 56), Color.WHITE,
                new Color(244, 190, 84), Color.BLACK, new Color(168, 61, 53)),
        OCEAN("Ocean", new Color(225, 238, 239), new Color(250, 253, 252),
                new Color(42, 91, 111), Color.WHITE, new Color(180, 48, 57), Color.WHITE,
                new Color(242, 194, 89), new Color(35, 43, 46), new Color(174, 51, 56)),
        NIGHT("Night", new Color(38, 45, 48), new Color(55, 64, 67),
                new Color(35, 105, 101), new Color(245, 249, 244), new Color(174, 54, 63), Color.WHITE,
                new Color(224, 174, 78), new Color(38, 35, 30), new Color(255, 132, 132));

        final String label;
        final Color background;
        final Color surface;
        final Color header;
        final Color headerText;
        final Color holiday;
        final Color holidayText;
        final Color today;
        final Color todayText;
        final Color weekendText;

        Palette(String label, Color background, Color surface, Color header, Color headerText,
                Color holiday, Color holidayText, Color today, Color todayText, Color weekendText) {
            this.label = label;
            this.background = background;
            this.surface = surface;
            this.header = header;
            this.headerText = headerText;
            this.holiday = holiday;
            this.holidayText = holidayText;
            this.today = today;
            this.todayText = todayText;
            this.weekendText = weekendText;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    private static Palette selected = Palette.CLASSIC;

    private CalendarTheme() {
    }

    static Palette getSelected() {
        return selected;
    }

    static void setSelected(Palette palette) {
        selected = palette;
    }

    static void apply(Component root) {
        if (root instanceof JPanel) {
            JPanel panel = (JPanel) root;
            if (Boolean.TRUE.equals(panel.getClientProperty("calendar.tab.header"))) {
                panel.setOpaque(false);
            } else if (Boolean.TRUE.equals(panel.getClientProperty("calendar.header"))) {
                root.setBackground(selected.header);
            } else {
                Object tabRole = panel.getClientProperty("calendar.tab.selected");
                if (Boolean.TRUE.equals(tabRole)) {
                    root.setBackground(selected.header);
                } else if (Boolean.FALSE.equals(tabRole)) {
                    root.setBackground(selected.surface);
                } else {
                    root.setBackground(selected.background);
                }
            }
        } else if (root instanceof JTabbedPane) {
            root.setBackground(selected.surface);
            root.setForeground(textColor());
        } else if (root instanceof JTextComponent) {
            root.setBackground(selected.surface);
            root.setForeground(textColor());
            ((JTextComponent) root).setCaretColor(textColor());
        } else if (root instanceof AbstractButton) {
            styleButton((AbstractButton) root);
        } else if (root instanceof JLabel) {
            Component parent = root.getParent();
            if (parent instanceof JPanel
                    && Boolean.TRUE.equals(((JPanel) parent).getClientProperty("calendar.header"))) {
                root.setForeground(selected.headerText);
            } else if (parent instanceof JPanel) {
                Object selectedTab = ((JPanel) parent).getClientProperty("calendar.tab.selected");
                root.setForeground(Boolean.TRUE.equals(selectedTab) ? selected.header : textColor());
            } else {
                root.setForeground(textColor());
            }
        }

        if (root instanceof Container) {
            for (Component child : ((Container) root).getComponents()) {
                apply(child);
            }
        }
        root.repaint();
    }

    private static void styleButton(AbstractButton button) {
        Object role = button instanceof JComponent ? ((JComponent) button).getClientProperty("calendar.role") : null;
        button.setForeground(textColor());
        button.setBackground(selected.surface);
        if ("header".equals(role)) {
            button.setBackground(selected.header);
            button.setForeground(selected.headerText);
        } else if ("close-control".equals(role)) {
            button.setBackground(new Color(190, 35, 45));
            button.setForeground(Color.WHITE);
        } else if ("mode-selected".equals(role)) {
            button.setBackground(selected.header);
            button.setForeground(selected.headerText);
        } else if ("mode".equals(role)) {
            button.setBackground(selected.surface);
            button.setForeground(textColor());
        } else if ("title-control".equals(role)) {
            button.setBackground(selected.header);
            button.setForeground(selected.headerText);
        } else if ("holiday".equals(role)) {
            button.setBackground(selected.holiday);
            button.setForeground(selected.holidayText);
        } else if ("today".equals(role)) {
            button.setBackground(selected.today);
            button.setForeground(selected.todayText);
        } else if ("weekend".equals(role)) {
            button.setForeground(selected.weekendText);
        }
    }

    private static Color textColor() {
        return selected == Palette.NIGHT ? new Color(240, 242, 236) : new Color(35, 45, 43);
    }
}
