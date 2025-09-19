package com.example;

import com.example.repo.TodoRepository;
import com.example.model.Todo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/todos")
public class TodoController {
    private final TodoRepository repo;

    public TodoController(TodoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("items", repo.findAll());
        model.addAttribute("newTodo", new Todo());
        return "todos"; // templates/todos.html
    }

    @PostMapping
    public String add(@RequestParam("title") String title) {
        if (title != null && !title.trim().isEmpty()) {
            repo.add(title.trim());
        }
        return "redirect:/todos";
    }

    @PostMapping("/{id}/toggle")
    public String toggle(@PathVariable("id") long id) {
        repo.toggle(id);
        return "redirect:/todos";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable("id") long id) {
        repo.delete(id);
        return "redirect:/todos";
    }

    @PostMapping("/clear-completed")
    public String clearCompleted() {
        repo.clearCompleted();
        return "redirect:/todos";
    }
}
