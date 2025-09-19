package com.example.repo;

import com.example.model.Todo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Repository
public class TodoRepository {
    private final Map<Long, Todo> store = Collections.synchronizedMap(new LinkedHashMap<>());

    public List<Todo> findAll() {
        synchronized (store) {
            return new ArrayList<>(store.values());
        }
    }

    public Todo add(String title) {
        Todo t = new Todo(title);
        store.put(t.getId(), t);
        return t;
    }

    public void toggle(long id) {
        Todo t = store.get(id);
        if (t != null) {
            t.setDone(!t.isDone());
        }
    }

    public void delete(long id) {
        store.remove(id);
    }

    public void clearCompleted() {
        synchronized (store) {
            store.values().removeIf(Todo::isDone);
        }
    }
}
