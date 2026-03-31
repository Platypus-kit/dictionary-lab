import java.io.IOException;
import java.util.Map;

public interface DictionaryService {
    void load () throws IOException;
    void save () throws IOException;
    void add (String key, String value);
    void delete (String key);
    String find (String key);
    Map<String, String> getAll ();

}
