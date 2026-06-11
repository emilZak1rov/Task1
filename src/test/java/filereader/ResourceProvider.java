package filereader;

public class ResourceProvider {
    private static ConfigModel config;
    private static TestDataModel data;
    private static final String CONFIG_PATH = "config.json";
    private static final String DATA_PATH = "data.json";

    public static TestDataModel getData() {
        if (data == null) {
            data = FileDataReader.readAndParse(DATA_PATH, TestDataModel.class);
        }
        return data;
    }

    public static ConfigModel getConfig() {
        if (config == null) {
            config = FileDataReader.readAndParse(CONFIG_PATH, ConfigModel.class);
        }
        return config;
    }
}