import java.util.*;
import java.io.*;

public class Main {

    static class Task {
        String text;

        Task(String text) {
            this.text = text;
        }
    }

    static ArrayList<Task> tasks = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static String filename = "tasks.txt";

    public static void main(String[] args) {

        loadTasks();

        while (true) {

            System.out.println("\n1. Показать задачи");
            System.out.println("2. Добавить задачу");
            System.out.println("3. Удалить задачу");
            System.out.println("0. Выход");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                showTasks();
            } else if (choice.equals("2")) {
                addTask();
            } else if (choice.equals("3")) {
                deleteTask();
            } else if (choice.equals("0")) {
                saveTasks();
                break;
            }
        }
    }

    static void showTasks() {
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i).text);
        }
    }

    static void addTask() {
        System.out.print("Введите задачу: ");
        String text = scanner.nextLine();
        tasks.add(new Task(text));
        saveTasks();
    }

    static void deleteTask() {

        showTasks();

        System.out.print("Введите номер задачи: ");
        int n = Integer.parseInt(scanner.nextLine());

        if (n > 0 && n <= tasks.size()) {
            tasks.remove(n - 1);
        }

        saveTasks();
    }

    static void saveTasks() {

        try {
            PrintWriter writer = new PrintWriter(filename);

            for (Task t : tasks) {
                writer.println(t.text);
            }

            writer.close();

        } catch (Exception e) {
            System.out.println("Ошибка сохранения");
        }
    }

    static void loadTasks() {

        try {

            File file = new File(filename);

            if (!file.exists()) return;

            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {
                tasks.add(new Task(reader.nextLine()));
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("Ошибка загрузки");
        }
    }
}