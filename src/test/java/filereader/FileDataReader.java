package filereader;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;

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
            throw new IllegalArgumentException("ОШИБКА: Путь к файлу не может быть null или пустым");
        }
        try {
            Path path = Paths.get(filePath);
            String jsonContent = Files.readString(path);
            if (jsonContent == null || jsonContent.trim().isEmpty()) {
                throw new IllegalStateException(String.format("ОШИБКА: Файл пуст: %s", filePath));
            }
            var temp = gson.fromJson(jsonContent, classType);
            return temp;
        } catch (IOException e) {
            throw new RuntimeException("ОШИБКА: Ошибка при чтении файла: " + filePath);
        } catch (JsonSyntaxException e) {
            throw new RuntimeException("ОШИБКА: Не удалось распарсить JSON в объект типа " + classType.getSimpleName());
        }
    }
}
