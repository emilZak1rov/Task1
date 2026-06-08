package filereader;

public class ResourceProvider {
    private static TestDataModel data;
    private static final String dataPath = "data.json";

    public static TestDataModel getData() {
        if (data == null) {
            data = FileDataReader.readAndParse(dataPath, TestDataModel.class);
        }
        return data;
    }
}