package repository;

import java.util.*;

public class BaseRepository<T> {
    private final Map<String, T> storeById = new HashMap<>();
    private final List<T> store = new ArrayList<>();

    public void add(String id, T obj) {
        if (id != null && obj != null) {
            storeById.put(id, obj);
            store.add(obj);
        }
    }

    public T getById(String id) {
        return storeById.get(id);
    }

    public List<T> listAll() {
        return Collections.unmodifiableList(store);
    }

    public boolean exists(String id) {
        return storeById.containsKey(id);
    }
}
