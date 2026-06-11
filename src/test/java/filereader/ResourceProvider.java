package filereader;

public class ResourceProvider {
    private static TestDataModel data;
    private static final String DATA_PATH = "data.json";

    public static TestDataModel getData() {
        if (data == null) {
            data = FileDataReader.readAndParse(DATA_PATH, TestDataModel.class);
        }
        return data;
    }
}