package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Бизнес-логика списка задач: добавление, удаление, отметка выполнения,
 * очистка и поиск по подстроке.
 */
public class TodoList {

    private final List<TodoItem> items = new ArrayList<>();

    public void add(String title) {
        if (title == null) {
            return;
        }
        String normalizedTitle = title.trim();
        if (!normalizedTitle.isEmpty()) {
            items.add(new TodoItem(normalizedTitle));
        }
    }

    public boolean remove(int index) {
        if (!isValidIndex(index)) {
            return false;
        }
        items.remove(index);
        return true;
    }

    /** Отмечает задачу выполненной. Возвращает false, если индекс вне диапазона. */
    public boolean markDone(int index) {
        if (!isValidIndex(index)) {
            return false;
        }
        items.get(index).markDone();
        return true;
    }

    public boolean isDone(int index) {
        return isValidIndex(index) && items.get(index).isDone();
    }

    /** Удаляет все задачи вместе с отметками выполнения. */
    public void clear() {
        items.clear();
    }

    /**
     * Поиск задач по подстроке без учёта регистра.
     *
     * @param query искомая подстрока
     * @return индексы найденных задач в порядке их следования
     */
    public List<Integer> search(String query) {
        List<Integer> foundIndexes = new ArrayList<>();
        if (query == null) {
            return foundIndexes;
        }
        String needle = query.trim().toLowerCase(Locale.ROOT);
        if (needle.isEmpty()) {
            return foundIndexes;
        }
        for (int i = 0; i < items.size(); i++) {
            String haystack = items.get(i).getTitle().toLowerCase(Locale.ROOT);
            if (haystack.contains(needle)) {
                foundIndexes.add(i);
            }
        }
        return foundIndexes;
    }

    public List<String> getAll() {
        List<String> titles = new ArrayList<>();
        for (TodoItem item : items) {
            titles.add(item.getTitle());
        }
        return titles;
    }

    public int size() {
        return items.size();
    }

    private boolean isValidIndex(int index) {
        return index >= 0 && index < items.size();
    }

    /** Одна задача списка: название и признак выполнения. */
    private static final class TodoItem {
        private final String title;
        private boolean done;

        private TodoItem(String title) {
            this.title = title;
        }

        private String getTitle() {
            return title;
        }

        private boolean isDone() {
            return done;
        }

        private void markDone() {
            this.done = true;
        }
    }
}