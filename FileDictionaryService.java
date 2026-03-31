import java.io.*;
import java.util.HashMap;
import java.util.Map;

public abstract class FileDictionaryService implements DictionaryService {
    protected Map<String, String> dictionary = new HashMap<String, String>();
    protected String filePath;
    public FileDictionaryService (String filePath) {
        this.filePath = filePath;
    }

    protected abstract boolean isValidKey(String key);

    @Override
    public void load() throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] words = line.split("=");
                if (words.length == 2) {
                    dictionary.put(words[0], words[1]);
                }
            }
        }
    }

    @Override
    public void save() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (var entry : dictionary.entrySet()) {
                writer.write(entry.getKey() + "=" + entry.getValue() + "\n");
            }
        }
    }

    @Override
    public void add(String key, String value) {
        if (!isValidKey(key)) {
            throw new IllegalArgumentException("неверный ключ");
        }
        dictionary.put(key, value);
    }

    @Override
    public void delete(String key) {
        dictionary.remove(key);
    }

    @Override
    public String find(String key) {
        return dictionary.get(key);
    }

    @Override
    public Map<String, String> getAll() {
        return dictionary;
    }
}