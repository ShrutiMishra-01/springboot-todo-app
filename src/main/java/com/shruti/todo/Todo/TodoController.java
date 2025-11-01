package com.shruti.todo.Todo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/todos")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    // ✅ Redirect root URL ("/") to /todos
    @GetMapping("/")
    public String redirectToTodos() {
        return "redirect:/todos";
    }

    // ✅ Display all todos
    @GetMapping({"", "/"})
public String viewTodos(Model model) {
    model.addAttribute("todos", todoService.getAllTodos());
    return "todos"; // loads todos.html
}


    // ✅ Show add form
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("todo", new Todo());
        return "addtodo";
    }

    // ✅ Save new todo
    @PostMapping
    public String saveTodo(@ModelAttribute("todo") Todo todo) {
        todoService.saveTodo(todo);
        return "redirect:/todos";
    }

    // ✅ Show edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("todo", todoService.getTodoById(id));
        return "edittodo";
    }

    // ✅ Update existing todo
    @PostMapping("/update/{id}")
    public String updateTodo(@PathVariable Long id, @ModelAttribute("todo") Todo todo) {
        todo.setId(id);
        todoService.saveTodo(todo);
        return "redirect:/todos";
    }

    // ✅ Delete todo
    @GetMapping("/delete/{id}")
    public String deleteTodo(@PathVariable Long id) {
        todoService.deleteById(id);
        return "redirect:/todos";
    }

    // ✅ Mark todo as done
    @GetMapping("/done/{id}")
    public String markAsDone(@PathVariable Long id) {
        todoService.markAsDone(id);
        return "redirect:/todos";
    }

    @GetMapping("/test")
@ResponseBody
public String test() {
    return "Controller is working!";
}

}
