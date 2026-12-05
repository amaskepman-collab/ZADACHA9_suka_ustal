package ru.vsu.cs.course1;

import java.io.*;
import java.util.*;

public class Task22Console {

    public static class InputArgs {
        public String inputFile;
        public String outputFile;
    }

    public static InputArgs parseCmdArgs(String[] args) {
        InputArgs a = new InputArgs();
        for (int i = 0; i < args.length; i++) {
            String s = args[i];
            if (s.equals("-i")) {
                a.inputFile = args[++i];
            } else if (s.equals("-o")) {
                a.outputFile = args[++i];
            } else if (s.startsWith("--input-file=")) {
                a.inputFile = s.substring("--input-file=".length());
            } else if (s.startsWith("--output-file=")) {
                a.outputFile = s.substring("--output-file=".length());
            }
        }
        return a;
    }

    public static List<Integer> readList(BufferedReader br) throws IOException {
        String line = br.readLine();
        if (line == null) throw new IOException("Недостаточно строк во входном файле");
        List<Integer> list = new ArrayList<>();
        StringTokenizer st = new StringTokenizer(line, " ,;");
        while (st.hasMoreTokens()) {
            list.add(Integer.parseInt(st.nextToken()));
        }
        return list;
    }

    public static void writeList(PrintWriter pw, List<Integer> list) {
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) pw.print(" ");
            pw.print(list.get(i));
        }
        pw.println();
    }

    public static void main(String[] args) {
        InputArgs a = parseCmdArgs(args);

        if (a.inputFile == null || a.outputFile == null) {
            System.err.println("Использование: java ru.vsu.cs.course1.Task22Console -i input.txt -o output.txt");
            System.exit(1);
        }
        File in = new File(a.inputFile);
        if (!in.exists()) {
            System.err.println("Входной файл не найден: " + a.inputFile);
            System.exit(2);
        }

        try (BufferedReader br = new BufferedReader(new FileReader(in));
             PrintWriter pw = new PrintWriter(new FileWriter(a.outputFile))) {

            List<Integer> list1 = readList(br);
            List<Integer> list2 = readList(br);
            List<Integer> result = Task22Logic.createNewList(list1, list2);
            writeList(pw, result);

        } catch (IOException e) {
            System.err.println("Ошибка ввода-вывода: " + e.getMessage());
            System.exit(3);
        }
    }
}