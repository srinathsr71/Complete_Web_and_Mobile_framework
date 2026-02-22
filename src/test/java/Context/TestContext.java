package Context;
import java.util.HashMap;
import java.util.Map;

public class TestContext {

    private final Map<String, Object> data = new HashMap<>();

    // store any type of data
    public void set(String key, Object value) {
        data.put(key, value);
    }

    // get a specific type
    public <T> T get(String key, Class<T> clazz) {
        return clazz.cast(data.get(key));
    }

    public boolean contains(String key) {
        return data.containsKey(key);
    }
}

