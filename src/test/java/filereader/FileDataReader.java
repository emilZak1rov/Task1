package filereader;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import utils.LogUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileDataReader {
    private static final Gson gson = new GsonBuilder().create();

    private FileDataReader() {
    }

    public static <T> T readAndParse(String filePath, Class<T> classType) {
        if (filePath == null || filePath.trim().isEmpty()) {
            LogUtils.logError("ОШИБКА: Путь к файлу не может быть null или пустым");
            throw new IllegalArgumentException("ОШИБКА: Путь к файлу не может быть null или пустым");
        }
        try {
            Path path = Paths.get(filePath);
            String jsonContent = Files.readString(path);
            if (jsonContent == null || jsonContent.trim().isEmpty()) {
                LogUtils.logError(String.format("ОШИБКА: Файл пуст: %s", filePath));
                throw new IllegalStateException(String.format("ОШИБКА: Файл пуст: %s", filePath));
            }
            var temp = gson.fromJson(jsonContent, classType);
            return temp;
        } catch (IOException e) {
            LogUtils.logError("ОШИБКА: Ошибка при чтении файла: " + filePath);
            throw new RuntimeException("ОШИБКА: Ошибка при чтении файла: " + filePath);
        } catch (JsonSyntaxException e) {
            LogUtils.logError("ОШИБКА: Не удалось распарсить JSON в объект типа " + classType.getSimpleName());
            throw new RuntimeException("ОШИБКА: Не удалось распарсить JSON в объект типа " + classType.getSimpleName());
        }
    }
}
