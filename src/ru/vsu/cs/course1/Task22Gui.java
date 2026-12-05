package ru.vsu.cs.course1;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
public class Task22Gui extends JFrame {

    private final DefaultTableModel model = new DefaultTableModel();
    private final JTable table = new JTable(model);

    public Task22Gui() {
        setTitle("Задача 22");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 300);
        setLayout(new BorderLayout());

        model.addColumn("Список 1");
        model.addColumn("Список 2");

        JPanel buttons = new JPanel();
        JButton loadBtn = new JButton("Загрузить из файла");
        JButton saveBtn = new JButton("Сохранить в файл");
        JButton calcBtn = new JButton("Вычислить");
        buttons.add(loadBtn);
        buttons.add(saveBtn);
        buttons.add(calcBtn);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        loadBtn.addActionListener(e -> {
            JFileChooser fc = new JFileChooser(".");
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                try {
                    Integer[][] data = readFileToMatrix(fc.getSelectedFile());
                    matrixToTable(data);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Ошибка: " + ex.getMessage());
                }
            }
        });

        saveBtn.addActionListener(e -> {
            JFileChooser fc = new JFileChooser(".");
            if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                try {
                    Integer[][] data = tableToMatrix();
                    writeMatrixToFile(data, fc.getSelectedFile());
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Ошибка: " + ex.getMessage());
                }
            }
        });

        calcBtn.addActionListener(e -> {
            List<Integer> l1 = columnToList(0);
            List<Integer> l2 = columnToList(1);
            List<Integer> res = Task22Logic.createNewList(l1, l2);
            JOptionPane.showMessageDialog(this, res.toString());
        });
    }

    private static Integer[][] readFileToMatrix(File f) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            List<List<Integer>> rows = new ArrayList<>();
            String line;
            while ((line = br.readLine()) != null) {
                List<Integer> row = new ArrayList<>();
                StringTokenizer st = new StringTokenizer(line, " ,;");
                while (st.hasMoreTokens()) row.add(Integer.parseInt(st.nextToken()));
                rows.add(row);
            }
            int maxCols = 0;
            for (List<Integer> r : rows) maxCols = Math.max(maxCols, r.size());
            Integer[][] m = new Integer[rows.size()][maxCols];
            for (int i = 0; i < rows.size(); i++)
                for (int j = 0; j < rows.get(i).size(); j++)
                    m[i][j] = rows.get(i).get(j);
            return m;
        }
    }

    private void matrixToTable(Integer[][] m) {
        model.setRowCount(0);
        model.setColumnCount(0);
        int cols = m.length == 0 ? 0 : m[0].length;
        for (int j = 0; j < cols; j++) model.addColumn("Столбец " + (j + 1));
        for (Integer[] row : m) model.addRow(row);
    }

    private Integer[][] tableToMatrix() {
        int r = model.getRowCount(), c = model.getColumnCount();
        Integer[][] m = new Integer[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++) {
                Object v = model.getValueAt(i, j);
                if (v != null && !v.toString().trim().isEmpty())
                    m[i][j] = Integer.parseInt(v.toString().trim());
            }
        return m;
    }

    private static void writeMatrixToFile(Integer[][] m, File f) throws IOException {
        try (PrintWriter pw = new PrintWriter(f)) {
            for (Integer[] row : m) {
                for (int j = 0; j < row.length; j++) {
                    if (j > 0) pw.print(" ");
                    if (row[j] != null) pw.print(row[j]);
                }
                pw.println();
            }
        }
    }

    private List<Integer> columnToList(int col) {
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < model.getRowCount(); i++) {
            Object v = model.getValueAt(i, col);
            if (v != null && !v.toString().trim().isEmpty())
                res.add(Integer.parseInt(v.toString().trim()));
        }
        return res;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Task22Gui().setVisible(true));
    }
}