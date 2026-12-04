import org.example.TodoList;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TodoListTest {

    // ---------- Базовое поведение ----------

    @Test
    void addAndList() {
        TodoList todoList = new TodoList();
        todoList.add("  task1 ");
        assertEquals(1, todoList.size());
        assertEquals("task1", todoList.getAll().get(0));
    }

    @Test
    void remove() {
        TodoList todoList = new TodoList();
        todoList.add("a");
        todoList.add("b");
        assertTrue(todoList.remove(0));
        assertEquals(1, todoList.size());
        assertFalse(todoList.remove(10));
    }

    @Test
    void addEmptyIgnored() {
        TodoList todoList = new TodoList();
        todoList.add("   ");
        assertEquals(0, todoList.size());
    }

    @Test
    void addNullIgnored() {
        TodoList todoList = new TodoList();
        todoList.add(null);
        assertEquals(0, todoList.size());
    }

    @Test
    void getAllReturnsDefensiveCopy() {
        TodoList todoList = new TodoList();
        todoList.add("a");
        todoList.getAll().clear();
        assertEquals(1, todoList.size());
    }

    // ---------- clear ----------

    @Test
    void clearRemovesAllTasks() {
        TodoList todoList = new TodoList();
        todoList.add("a");
        todoList.add("b");
        todoList.clear();
        assertEquals(0, todoList.size());
        assertTrue(todoList.getAll().isEmpty());
    }

    @Test
    void clearOnEmptyListIsSafe() {
        TodoList todoList = new TodoList();
        todoList.clear();
        assertEquals(0, todoList.size());
    }

    @Test
    void clearResetsDoneFlags() {
        TodoList todoList = new TodoList();
        todoList.add("a");
        todoList.markDone(0);
        todoList.clear();
        todoList.add("b");
        assertFalse(todoList.isDone(0));
    }

    // ---------- done ----------

    @Test
    void markDoneSetsFlagOnlyForRequestedTask() {
        TodoList todoList = new TodoList();
        todoList.add("a");
        todoList.add("b");
        assertTrue(todoList.markDone(1));
        assertFalse(todoList.isDone(0));
        assertTrue(todoList.isDone(1));
    }

    @Test
    void markDoneReturnsFalseForInvalidIndex() {
        TodoList todoList = new TodoList();
        todoList.add("a");
        assertFalse(todoList.markDone(-1));
        assertFalse(todoList.markDone(5));
        assertFalse(todoList.isDone(5));
    }

    @Test
    void doneFlagFollowsTaskAfterRemoval() {
        TodoList todoList = new TodoList();
        todoList.add("a");
        todoList.add("b");
        todoList.markDone(1);
        todoList.remove(0);
        assertEquals(1, todoList.size());
        assertEquals("b", todoList.getAll().get(0));
        assertTrue(todoList.isDone(0));
    }

    // ---------- search ----------

    @Test
    void searchFindsSubstringIgnoringCase() {
        TodoList todoList = new TodoList();
        todoList.add("Buy milk");
        todoList.add("Call mom");
        todoList.add("buy bread");
        assertEquals(List.of(0, 2), todoList.search("BUY"));
    }

    @Test
    void searchReturnsEmptyListWhenNoMatches() {
        TodoList todoList = new TodoList();
        todoList.add("Buy milk");
        assertTrue(todoList.search("pizza").isEmpty());
    }

    @Test
    void searchIgnoresBlankQuery() {
        TodoList todoList = new TodoList();
        todoList.add("Buy milk");
        assertTrue(todoList.search("   ").isEmpty());
        assertTrue(todoList.search(null).isEmpty());
    }

    @Test
    void searchAfterRemoveUsesCurrentIndexes() {
        TodoList todoList = new TodoList();
        todoList.add("Buy milk");
        todoList.add("Call mom");
        todoList.add("buy bread");
        todoList.remove(0);
        assertEquals(List.of(1), todoList.search("buy"));
    }
}