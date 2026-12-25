package ethiopiancalendar3;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.Window;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import javax.swing.JComboBox;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JList;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.JSpinner;
import javax.swing.SwingUtilities;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerDateModel;
import javax.swing.Timer;

public class ToDoPanel extends JPanel {
    private static final java.awt.Font ETHIOPIC_FONT = new java.awt.Font("Nyala", java.awt.Font.PLAIN, 16);
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");

    private final DefaultListModel<TodoTask> tasks = new DefaultListModel<>();
    private final JList<TodoTask> taskList = new JList<>(tasks);

    public ToDoPanel() {
        super(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taskList.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public java.awt.Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean selected, boolean focused) {
                super.getListCellRendererComponent(list, value, index, selected, focused);
                TodoTask task = (TodoTask) value;
                LocalDateTime deadline = LocalDateTime.ofInstant(task.deadline.toInstant(), ZoneId.systemDefault());
                EthiopianDate startDate = EthiopianDate.fromGregorian(task.startDate);
                EthiopianDate endDate = EthiopianDate.fromGregorian(deadline.toLocalDate());
                String overdue = task.status == TaskStatus.IN_PROGRESS && task.deadline.before(new Date())
                    ? "  |  " + AppLanguage.text("ዘግይቷል") : "";
                setFont(ETHIOPIC_FONT);
                setText(task.title + "  |  " + task.status + "  |  " + formatEthiopianDate(startDate)
                    + " - " + formatEthiopianDate(endDate) + " "
                    + TIME_FORMAT.format(deadline.toLocalTime()) + overdue);
                return this;
            }
        });
        JScrollPane taskScrollPane = new JScrollPane(taskList);
        taskScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        taskScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        add(taskScrollPane, BorderLayout.CENTER);

        JButton addButton = new JButton(AppLanguage.text("Add task"));
        JButton editButton = new JButton(AppLanguage.text("Edit task"));
        JButton deleteButton = new JButton(AppLanguage.text("Delete task"));
        JButton exportButton = new JButton(AppLanguage.text("Export tasks"));
        addButton.setFont(ETHIOPIC_FONT);
        editButton.setFont(ETHIOPIC_FONT);
        deleteButton.setFont(ETHIOPIC_FONT);
        exportButton.setFont(ETHIOPIC_FONT);
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.TRAILING, 6, 0));
        controls.add(addButton);
        controls.add(editButton);
        controls.add(deleteButton);
        controls.add(exportButton);
        JLabel sectionTitle = new JLabel(AppLanguage.text("ስራ"));
        sectionTitle.setFont(new java.awt.Font("Nyala", java.awt.Font.BOLD, 20));
        JPanel header = new JPanel(new BorderLayout());
        header.add(sectionTitle, BorderLayout.WEST);
        header.add(controls, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        editButton.setEnabled(false);
        deleteButton.setEnabled(false);
        taskList.addListSelectionListener(event -> {
            boolean hasSelection = taskList.getSelectedIndex() >= 0;
            editButton.setEnabled(hasSelection);
            deleteButton.setEnabled(hasSelection);
        });
        addButton.addActionListener(event -> addTask());
        editButton.addActionListener(event -> editTask());
        deleteButton.addActionListener(event -> tasks.remove(taskList.getSelectedIndex()));
        exportButton.addActionListener(event -> exportTasks());
        MouseAdapter addOnDoubleClick = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                if (event.getClickCount() == 2) {
                    int clickedIndex = taskList.locationToIndex(event.getPoint());
                    if (clickedIndex >= 0 && taskList.getCellBounds(clickedIndex, clickedIndex).contains(event.getPoint())) {
                        taskList.setSelectedIndex(clickedIndex);
                        editTask();
                    } else {
                        addTask();
                    }
                }
            }
        };
        taskList.addMouseListener(addOnDoubleClick);
        taskScrollPane.getViewport().addMouseListener(addOnDoubleClick);

        new Timer(10000, event -> checkDeadlines()).start();
    }

    private void addTask() {
        TodoTask task = showTaskDialog(null);
        if (task != null) {
            tasks.addElement(task);
            taskList.setSelectedIndex(tasks.size() - 1);
            taskList.ensureIndexIsVisible(tasks.size() - 1);
            checkDeadlines();
        }
    }

    private void editTask() {
        int index = taskList.getSelectedIndex();
        if (index < 0) {
            return;
        }
        TodoTask updated = showTaskDialog(tasks.get(index));
        if (updated != null) {
            tasks.set(index, updated);
            taskList.setSelectedIndex(index);
            checkDeadlines();
        }
    }

    private TodoTask showTaskDialog(TodoTask existing) {
        JTextField titleField = new JTextField(existing == null ? "" : existing.title, 30);
        titleField.setFont(ETHIOPIC_FONT);
        JTextArea detailsField = new JTextArea(existing == null ? "" : existing.details, 5, 30) {
            @Override
            protected void paintComponent(Graphics graphics) {
                super.paintComponent(graphics);
                Insets margin = getMargin();
                int rowHeight = getFontMetrics(getFont()).getHeight();
                graphics.setColor(new Color(205, 211, 207));
                for (int y = margin.top + rowHeight; y < getHeight(); y += rowHeight) {
                    graphics.drawLine(margin.left, y, getWidth() - margin.right, y);
                }
            }
        };
        detailsField.setFont(ETHIOPIC_FONT);
        detailsField.setLineWrap(true);
        detailsField.setWrapStyleWord(true);
        detailsField.setMargin(new Insets(4, 8, 4, 8));
        JScrollPane detailsScrollPane = new JScrollPane(detailsField);
        detailsScrollPane.setPreferredSize(new java.awt.Dimension(420, 110));
        detailsScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        detailsScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        Date initialDeadline = existing == null
                ? new Date(System.currentTimeMillis() + 3600000) : existing.deadline;
        LocalDate initialGregorianDate = initialDeadline.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate[] selectedTaskDates = {
            existing == null ? LocalDate.now() : existing.startDate,
            initialGregorianDate
        };
        JPanel startDateInput = createTaskDateInput(selectedTaskDates, 0);
        JPanel endDateInput = createTaskDateInput(selectedTaskDates, 1);
        JSpinner deadlineSpinner = new JSpinner(new SpinnerDateModel(initialDeadline, null, null,
                Calendar.MINUTE));
        deadlineSpinner.setEditor(new JSpinner.DateEditor(deadlineSpinner, "HH:mm"));
        ((JSpinner.DefaultEditor) deadlineSpinner.getEditor()).getTextField().setFont(ETHIOPIC_FONT);
        deadlineSpinner.setPreferredSize(new java.awt.Dimension(120, 34));

        JComboBox<TaskStatus> statusField = new JComboBox<>(TaskStatus.values());
        statusField.setFont(ETHIOPIC_FONT);
        statusField.setSelectedItem(existing == null ? TaskStatus.IN_PROGRESS : existing.status);
        statusField.setPreferredSize(new java.awt.Dimension(260, 34));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        GridBagConstraints formConstraints = new GridBagConstraints();
        formConstraints.insets = new Insets(7, 8, 7, 8);
        addFormRow(form, formConstraints, 0, AppLanguage.text("Task name"), titleField, false);
        addFormRow(form, formConstraints, 1, AppLanguage.text("Task details"), detailsScrollPane, true);
        addFormRow(form, formConstraints, 2, AppLanguage.text("Start date"), startDateInput, false);
        addFormRow(form, formConstraints, 3, AppLanguage.text("End date"), endDateInput, false);
        addFormRow(form, formConstraints, 4, AppLanguage.text("End time"), deadlineSpinner, false);
        addFormRow(form, formConstraints, 5, AppLanguage.text("Status"), statusField, false);

        while (JOptionPane.showConfirmDialog(this, form,
                AppLanguage.text(existing == null ? "Add task" : "Edit task"),
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) == JOptionPane.OK_OPTION) {
            String title = titleField.getText().trim();
            if (!title.isEmpty()) {
                if (selectedTaskDates[0].isAfter(selectedTaskDates[1])) {
                    JOptionPane.showMessageDialog(this,
                            AppLanguage.text("Start date must be on or before the end date."),
                            AppLanguage.text("Invalid date range"), JOptionPane.WARNING_MESSAGE);
                    continue;
                }
                Calendar time = Calendar.getInstance();
                time.setTime((Date) deadlineSpinner.getValue());
                EthiopianDate ethiopianDate = EthiopianDate.fromGregorian(selectedTaskDates[1]);
                LocalDate gregorianDate = EthiopianDate.toGregorian(ethiopianDate.year,
                    ethiopianDate.month, ethiopianDate.day);
                LocalDateTime deadline = LocalDateTime.of(gregorianDate,
                    LocalTime.of(time.get(Calendar.HOUR_OF_DAY), time.get(Calendar.MINUTE)));
                Date deadlineDate = Date.from(deadline.atZone(ZoneId.systemDefault()).toInstant());
                return new TodoTask(title, detailsField.getText().trim(), selectedTaskDates[0], deadlineDate,
                    (TaskStatus) statusField.getSelectedItem());
            }
                JOptionPane.showMessageDialog(this, AppLanguage.text("የስራ ስም ያስገቡ"),
                    AppLanguage.text("ስራ ስም ያስፈልጋል"), JOptionPane.WARNING_MESSAGE);
        }
        return null;
    }

    private JPanel createTaskDateInput(LocalDate[] selectedDates, int index) {
        JTextField dateField = new JTextField(
                formatEthiopianDate(EthiopianDate.fromGregorian(selectedDates[index])), 20);
        dateField.setEditable(false);
        dateField.setFont(ETHIOPIC_FONT);
        dateField.setPreferredSize(new java.awt.Dimension(260, 34));
        JButton chooseDateButton = new JButton(AppLanguage.text("Choose date"));
        chooseDateButton.setFont(ETHIOPIC_FONT);
        chooseDateButton.addActionListener(event -> chooseTaskDate(selectedDates, index, dateField));
        JPanel dateInput = new JPanel(new BorderLayout(6, 0));
        dateInput.add(dateField, BorderLayout.CENTER);
        dateInput.add(chooseDateButton, BorderLayout.EAST);
        return dateInput;
    }

    private void chooseTaskDate(LocalDate[] selectedDates, int index, JTextField dateField) {
        LocalDate selected = EthiopianDatePickerDialog.choose(
                SwingUtilities.getWindowAncestor(this), selectedDates[index]);
        if (selected != null) {
            selectedDates[index] = selected;
            dateField.setText(formatEthiopianDate(EthiopianDate.fromGregorian(selected)));
        }
    }

    private void exportTasks() {
        LocalDate[] selectedDates = {null, null};
        JTextField fromField = new JTextField(AppLanguage.text("Any date"), 18);
        JTextField toField = new JTextField(AppLanguage.text("Any date"), 18);
        fromField.setEditable(false);
        toField.setEditable(false);
        fromField.setFont(ETHIOPIC_FONT);
        toField.setFont(ETHIOPIC_FONT);

        JButton chooseFrom = new JButton(AppLanguage.text("Choose"));
        JButton chooseTo = new JButton(AppLanguage.text("Choose"));
        chooseFrom.setFont(ETHIOPIC_FONT);
        chooseTo.setFont(ETHIOPIC_FONT);
        chooseFrom.addActionListener(event -> chooseExportDate(selectedDates, 0, fromField));
        chooseTo.addActionListener(event -> chooseExportDate(selectedDates, 1, toField));

        JPanel fromRow = new JPanel(new BorderLayout(6, 0));
        fromRow.add(fromField, BorderLayout.CENTER);
        fromRow.add(chooseFrom, BorderLayout.EAST);
        JPanel toRow = new JPanel(new BorderLayout(6, 0));
        toRow.add(toField, BorderLayout.CENTER);
        toRow.add(chooseTo, BorderLayout.EAST);
        JPanel rangeForm = new JPanel(new GridLayout(2, 2, 8, 8));
        rangeForm.add(createFormLabel(AppLanguage.text("From date (optional)")));
        rangeForm.add(fromRow);
        rangeForm.add(createFormLabel(AppLanguage.text("To date (optional)")));
        rangeForm.add(toRow);

        int result = JOptionPane.showConfirmDialog(this, rangeForm, AppLanguage.text("Export tasks"),
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result != JOptionPane.OK_OPTION) {
            return;
        }
        if (selectedDates[0] != null && selectedDates[1] != null
                && selectedDates[0].isAfter(selectedDates[1])) {
                JOptionPane.showMessageDialog(this, AppLanguage.text("The start date must be before the end date."),
                    AppLanguage.text("Invalid date range"), JOptionPane.WARNING_MESSAGE);
            return;
        }

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle(AppLanguage.text("Export tasks as CSV"));
        chooser.setSelectedFile(new File("ethiopian-calendar-tasks.csv"));
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        Path output = chooser.getSelectedFile().toPath();
        if (!output.getFileName().toString().toLowerCase(java.util.Locale.ROOT).endsWith(".csv")) {
            output = output.resolveSibling(output.getFileName().toString() + ".csv");
        }
        writeTasks(output, selectedDates[0], selectedDates[1]);
    }

    private void chooseExportDate(LocalDate[] selectedDates, int index, JTextField dateField) {
        LocalDate initialDate = selectedDates[index] == null ? LocalDate.now() : selectedDates[index];
        LocalDate selected = EthiopianDatePickerDialog.choose(SwingUtilities.getWindowAncestor(this), initialDate);
        if (selected != null) {
            selectedDates[index] = selected;
            dateField.setText(formatEthiopianDate(EthiopianDate.fromGregorian(selected)));
        }
    }

    private void writeTasks(Path output, LocalDate fromDate, LocalDate toDate) {
        try (BufferedWriter writer = Files.newBufferedWriter(output, StandardCharsets.UTF_8)) {
            writer.write('\uFEFF');
                writer.write(csvCell(AppLanguage.text("Task name")) + ","
                    + csvCell(AppLanguage.text("Task details")) + ","
                    + csvCell(AppLanguage.text("Status")) + ","
                    + csvCell(AppLanguage.text("Start date")) + ","
                    + csvCell(AppLanguage.text("End date")) + ","
                    + csvCell(AppLanguage.text("Gregorian start date")) + ","
                    + csvCell(AppLanguage.text("Gregorian end date")));
            writer.newLine();
            for (int index = 0; index < tasks.size(); index++) {
                TodoTask task = tasks.get(index);
                LocalDateTime deadline = LocalDateTime.ofInstant(task.deadline.toInstant(), ZoneId.systemDefault());
                LocalDate deadlineDate = deadline.toLocalDate();
                if ((fromDate != null && deadlineDate.isBefore(fromDate))
                        || (toDate != null && deadlineDate.isAfter(toDate))) {
                    continue;
                }
                writer.write(csvCell(task.title));
                writer.write(',');
                writer.write(csvCell(task.details));
                writer.write(',');
                writer.write(csvCell(task.status.toString()));
                writer.write(',');
                writer.write(csvCell(formatEthiopianDate(EthiopianDate.fromGregorian(task.startDate))));
                writer.write(',');
                writer.write(csvCell(formatEthiopianDate(EthiopianDate.fromGregorian(deadlineDate))
                        + " " + TIME_FORMAT.format(deadline.toLocalTime())));
                writer.write(',');
                writer.write(csvCell(task.startDate.toString()));
                writer.write(',');
                writer.write(csvCell(deadline.toString()));
                writer.newLine();
            }
                JOptionPane.showMessageDialog(this, AppLanguage.text("Tasks exported successfully."),
                    AppLanguage.text("Export complete"), JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException exception) {
                JOptionPane.showMessageDialog(this, AppLanguage.text("Unable to export tasks: ") + exception.getMessage(),
                    AppLanguage.text("Export failed"), JOptionPane.ERROR_MESSAGE);
        }
    }

    private String csvCell(String value) {
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

    private void addFormRow(JPanel form, GridBagConstraints constraints, int row,
            String labelText, Component field, boolean multiline) {
        constraints.gridy = row;
        constraints.gridx = 0;
        constraints.weightx = 0;
        constraints.weighty = multiline ? 1 : 0;
        constraints.fill = GridBagConstraints.NONE;
        constraints.anchor = multiline ? GridBagConstraints.NORTHWEST : GridBagConstraints.WEST;
        form.add(createFormLabel(labelText), constraints);

        constraints.gridx = 1;
        constraints.weightx = 1;
        constraints.fill = multiline ? GridBagConstraints.BOTH : GridBagConstraints.HORIZONTAL;
        constraints.anchor = GridBagConstraints.WEST;
        form.add(field, constraints);
    }

    private void checkDeadlines() {
        Date now = new Date();
        for (int index = 0; index < tasks.size(); index++) {
            TodoTask task = tasks.get(index);
            if (task.status == TaskStatus.IN_PROGRESS && !task.alerted && !task.deadline.after(now)) {
                task.alerted = true;
                JOptionPane.showMessageDialog(this,
                    createFormLabel(AppLanguage.text("የመጨረሻ ቀን ደርሷል: ") + task.title),
                        AppLanguage.text("Deadline reminder"), JOptionPane.INFORMATION_MESSAGE);
            }
        }
        taskList.repaint();
    }

    private static String formatEthiopianDate(EthiopianDate date) {
        return AppLanguage.monthNames()[date.month] + " " + date.day + ", " + date.year + " " + AppLanguage.ethiopianEraLabel();
    }

    private static JLabel createFormLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(ETHIOPIC_FONT);
        return label;
    }

    private enum TaskStatus {
        IN_PROGRESS("In progress"),
        FINISHED("Finished"),
        CANCELED("Canceled");

        private final String label;

        TaskStatus(String label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return AppLanguage.text(label);
        }
    }

    private static final class TodoTask {
        private final String title;
        private final String details;
        private final LocalDate startDate;
        private final Date deadline;
        private final TaskStatus status;
        private boolean alerted;

        private TodoTask(String title, String details, LocalDate startDate, Date deadline, TaskStatus status) {
            this.title = title;
            this.details = details;
            this.startDate = startDate;
            this.deadline = deadline;
            this.status = status;
        }

        @Override
        public String toString() {
            return title;
        }
    }
}