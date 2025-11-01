package com.shruti.todo.Todo;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TodoService {

    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    // ✅ Get all todos
    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    // ✅ Save or update todo
    public void saveTodo(Todo todo) {
        todoRepository.save(todo);
    }

    // ✅ Get todo by ID
    public Todo getTodoById(Long id) {
        return todoRepository.findById(id).orElse(null);
    }

    // ✅ Delete todo
    public void deleteById(Long id) {
        todoRepository.deleteById(id);
    }

    // ✅ Mark todo as done
    public void markAsDone(Long id) {
        Todo todo = getTodoById(id);
        if (todo != null) {
            todo.setStatus(Todo.Status.DONE);
            todoRepository.save(todo);
        }
    }
}
