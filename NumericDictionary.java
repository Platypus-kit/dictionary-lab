public class NumericDictionary extends FileDictionaryService {
    public NumericDictionary(String filePath) {
        super(filePath);
    }

    @Override
    protected boolean isValidKey(String key) {
        return key.matches("[0-9]{5}");
    }
}
