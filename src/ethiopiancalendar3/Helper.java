package ethiopiancalendar3;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class Helper extends JFrame {
    private static final Font HELP_FONT = new Font("Nyala", Font.PLAIN, 16);

    public Helper() {
        super(AppLanguage.text("የአጠቃቀም እርዳታ"));
        setLayout(new BorderLayout(0, 10));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel title = new JLabel(AppLanguage.text("የኢትዮጵያ ቀን መቁጠሪያ"), JLabel.CENTER);
        title.setFont(HELP_FONT.deriveFont(Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(14, 12, 4, 12));

    JTextArea instructions = new JTextArea();
    instructions.setFont(HELP_FONT);
    instructions.setEditable(false);
    instructions.setLineWrap(true);
    instructions.setWrapStyleWord(true);
    instructions.setMargin(new java.awt.Insets(12, 16, 12, 16));
        instructions.setText(AppLanguage.helpText());

    JScrollPane scrollPane = new JScrollPane(instructions,
        JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
    JPanel content = new JPanel(new BorderLayout());
    content.setBorder(BorderFactory.createEmptyBorder(0, 8, 8, 8));
    content.add(scrollPane, BorderLayout.CENTER);
    add(title, BorderLayout.NORTH);
    add(content, BorderLayout.CENTER);

    setPreferredSize(new Dimension(700, 600));
    setMinimumSize(new Dimension(560, 420));
    pack();
    }
}
