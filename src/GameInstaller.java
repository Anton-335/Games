import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class GameInstaller {
    public static void main(String[] args) {

        String basePath = "C:/Users/user/Desktop/Games/";


        StringBuilder log = new StringBuilder();

        try {
            // Создание основных директорий
            File srcDir = createDirectory(basePath + "src", log);
            File resDir = createDirectory(basePath + "res", log);
            File savegamesDir = createDirectory(basePath + "savegames", log);
            File tempDir = createDirectory(basePath + "temp", log);

            if (srcDir != null) {
                // Создание поддиректорий в src
                File mainDir = createDirectory(srcDir.getPath() + "/main", log);
                File testDir = createDirectory(srcDir.getPath() + "/test", log);

                if (mainDir != null) {
                    // Создание файлов в main
                    createFile(mainDir.getPath() + "/Main.java", log);
                    createFile(mainDir.getPath() + "/Utils.java", log);
                }
            }

            if (resDir != null) {
                // Создание поддиректорий в res
                createDirectory(resDir.getPath() + "/drawables", log);
                createDirectory(resDir.getPath() + "/vectors", log);
                createDirectory(resDir.getPath() + "/icons", log);
            }

            if (tempDir != null) {
                // Создание файла temp.txt
                createFile(tempDir.getPath() + "/temp.txt", log);

                // Запись лога в файл temp.txt
                writeLogToFile(tempDir.getPath() + "/temp.txt", log.toString());
            }

            System.out.println("Установка завершена!");
            System.out.println("Лог операций:");
            System.out.println(log.toString());

        } catch (Exception e) {
            System.err.println("Ошибка во время установки: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Метод для создания директории
    private static File createDirectory(String path, StringBuilder log) {
        File dir = new File(path);
        if (dir.mkdirs()) {
            log.append("Директория создана успешно: ").append(path).append("\n");
            return dir;
        } else if (dir.exists()) {
            log.append("Директория уже существует: ").append(path).append("\n");
            return dir;
        } else {
            log.append("Ошибка создания директории: ").append(path).append("\n");
            return null;
        }
    }

    // Метод для создания файла
    private static void createFile(String path, StringBuilder log) {
        File file = new File(path);
        try {
            if (file.createNewFile()) {
                log.append("Файл создан успешно: ").append(path).append("\n");
            } else if (file.exists()) {
                log.append("Файл уже существует: ").append(path).append("\n");
            } else {
                log.append("Ошибка создания файла: ").append(path).append("\n");
            }
        } catch (IOException e) {
            log.append("Ошибка ввода-вывода при создании файла ")
                    .append(path).append(": ").append(e.getMessage()).append("\n");
        }
    }

    // Метод для записи лога в файл
    private static void writeLogToFile(String path, String content) {
        try (FileWriter writer = new FileWriter(path)) {
            writer.write(content);
            writer.flush();
        } catch (IOException e) {
            System.err.println("Ошибка записи в файл: " + e.getMessage());
        }
    }
}