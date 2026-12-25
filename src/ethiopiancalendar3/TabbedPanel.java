/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ethiopiancalendar3;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Rectangle;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JScrollPane;
import javax.swing.Scrollable;
import javax.swing.JToggleButton;

/**
 *
 * @author user
 */
public class TabbedPanel extends JPanel {

    private JTabbedPane tabbedPane;
    private JPanel calPanel;
    private JPanel convertPanel;
    private JPanel holyPanel;
    private CalPanelOne calPanel1;
    private CalPanelTwo calPanel2;
    private ECtoGCPanel ectoGc;
    private GCtoECPanel gctoEc;
    private CurrentYearHoly currentYearHoly;
    private UserRequestedHoly userRequestedHoly;
    Font f;

    public TabbedPanel() {

        f = new Font("Nyala", Font.BOLD, 14);
        setLayout(new BorderLayout());
        tabbedPane = new JTabbedPane();

        calPanel = new JPanel();
        convertPanel = new JPanel();
        holyPanel = new JPanel();

        calPanel1 = new CalPanelOne();
        calPanel2 = new CalPanelTwo();

        currentYearHoly = new CurrentYearHoly();
        userRequestedHoly = new UserRequestedHoly();

        calPanel.setLayout(new BorderLayout());
        calPanel.add(calPanel1, BorderLayout.CENTER);
        calPanel.add(calPanel2, BorderLayout.EAST);
        calPanel1.addPropertyChangeListener("calendarDate", event -> {
            calPanel.remove(calPanel2);
            calPanel2 = new CalPanelTwo();
            calPanel.add(calPanel2, BorderLayout.EAST);
            CalendarTheme.apply(calPanel2);
            calPanel.revalidate();
            calPanel.repaint();
        });

        // Holy panel
        holyPanel = createSinglePane(AppLanguage.text("የዚህ ዓመት"), createScrollableView(currentYearHoly),
            AppLanguage.text("ዓመት ይምረጡ"), createScrollableView(userRequestedHoly));

        ectoGc = new ECtoGCPanel();
        gctoEc = new GCtoECPanel();
        convertPanel = createSinglePane(AppLanguage.text("ከኢትዮጵያ ወደ ግሪጎሪያን"), ectoGc,
            AppLanguage.text("ከግሪጎሪያን ወደ ኢትዮጵያ"), gctoEc);

        //Panel titles
        tabbedPane.setFont(f);
        tabbedPane.setOpaque(false);
        tabbedPane.addTab(AppLanguage.text("ቀን መቁጠሪያ"), calPanel);
        tabbedPane.addTab(AppLanguage.text("ቀን መቀየሪያ"), convertPanel);
        tabbedPane.addTab(AppLanguage.text("በዓላትና አጽዋማት"), holyPanel);
        tabbedPane.addTab(AppLanguage.text("ስራ"), new ToDoPanel());
        installTabHeaders();

        add(tabbedPane, BorderLayout.CENTER);
        tabbedPane.setPreferredSize(new Dimension(800, 456));
        tabbedPane.setBackground(new Color(230, 190, 105));

        setPreferredSize(new Dimension(800, 500));
        setBackground(new Color(230, 190, 105));

    }

    int getSelectedTabIndex() {
        return tabbedPane.getSelectedIndex();
    }

    void setSelectedTabIndex(int index) {
        tabbedPane.setSelectedIndex(index);
    }

    private JPanel createSinglePane(String firstLabel, JPanel firstView, String secondLabel, JPanel secondView) {
        JPanel pane = new JPanel(new BorderLayout(0, 8));
        JPanel modeBar = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 6));
        CardLayout cardsLayout = new CardLayout();
        JPanel cards = new JPanel(cardsLayout);
        ButtonGroup modes = new ButtonGroup();
        JToggleButton firstMode = createModeButton(firstLabel);
        JToggleButton secondMode = createModeButton(secondLabel);
        modes.add(firstMode);
        modes.add(secondMode);
        firstMode.setSelected(true);
        cards.add(firstView, "first");
        cards.add(secondView, "second");
        modeBar.add(firstMode);
        modeBar.add(secondMode);
        firstMode.addActionListener(event -> {
            cardsLayout.show(cards, "first");
            updateModeButtons(firstMode, secondMode);
        });
        secondMode.addActionListener(event -> {
            cardsLayout.show(cards, "second");
            updateModeButtons(firstMode, secondMode);
        });
        pane.add(modeBar, BorderLayout.NORTH);
        pane.add(cards, BorderLayout.CENTER);
        updateModeButtons(firstMode, secondMode);
        return pane;
    }

    private JPanel createScrollableView(JPanel content) {
        JPanel view = new JPanel(new BorderLayout());
        ScrollableContent scrollableContent = new ScrollableContent(content);
        JScrollPane scrollPane = new JScrollPane(scrollableContent,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        view.add(scrollPane, BorderLayout.CENTER);
        return view;
    }

    private static final class ScrollableContent extends JPanel implements Scrollable {
        private ScrollableContent(JPanel content) {
            super(new BorderLayout());
            add(content, BorderLayout.CENTER);
        }

        @Override
        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        @Override
        public int getScrollableUnitIncrement(Rectangle visibleRect, int orientation, int direction) {
            return 24;
        }

        @Override
        public int getScrollableBlockIncrement(Rectangle visibleRect, int orientation, int direction) {
            return Math.max(24, orientation == javax.swing.SwingConstants.VERTICAL
                    ? visibleRect.height - 24 : visibleRect.width - 24);
        }

        @Override
        public boolean getScrollableTracksViewportWidth() {
            return true;
        }

        @Override
        public boolean getScrollableTracksViewportHeight() {
            return false;
        }
    }

    private JToggleButton createModeButton(String label) {
        JToggleButton button = new JToggleButton(label);
        button.setFont(f);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        return button;
    }

    private void updateModeButtons(JToggleButton first, JToggleButton second) {
        first.putClientProperty("calendar.role", first.isSelected() ? "mode-selected" : "mode");
        second.putClientProperty("calendar.role", second.isSelected() ? "mode-selected" : "mode");
        CalendarTheme.apply(first);
        CalendarTheme.apply(second);
    }

    private void installTabHeaders() {
        tabbedPane.setOpaque(true);
        tabbedPane.setBorder(BorderFactory.createEmptyBorder(4, 6, 6, 6));
        for (int index = 0; index < tabbedPane.getTabCount(); index++) {
            final int tabIndex = index;
            JPanel header = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
            header.setBorder(BorderFactory.createEmptyBorder(7, 16, 7, 16));
            header.setOpaque(false);
            header.putClientProperty("calendar.tab.header", Boolean.TRUE);
            JLabel title = new JLabel(tabbedPane.getTitleAt(index));
            title.setFont(f);
            header.add(title);
            MouseAdapter selectTab = new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent event) {
                    tabbedPane.setSelectedIndex(tabIndex);
                }
            };
            header.addMouseListener(selectTab);
            title.addMouseListener(selectTab);
            tabbedPane.setTabComponentAt(index, header);
        }
        tabbedPane.addChangeListener(event -> updateTabHeaderStyles());
        updateTabHeaderStyles();
    }

    private void updateTabHeaderStyles() {
        for (int index = 0; index < tabbedPane.getTabCount(); index++) {
            JPanel header = (JPanel) tabbedPane.getTabComponentAt(index);
                boolean selected = index == tabbedPane.getSelectedIndex();
                header.putClientProperty("calendar.tab.selected", selected);
                header.setBorder(BorderFactory.createMatteBorder(0, 0, 2,
                    0, selected ? CalendarTheme.getSelected().header : CalendarTheme.getSelected().surface));
                JLabel title = (JLabel) header.getComponent(0);
                title.setFont(f.deriveFont(selected ? Font.BOLD : Font.PLAIN));
            CalendarTheme.apply(header);
        }
    }

}
