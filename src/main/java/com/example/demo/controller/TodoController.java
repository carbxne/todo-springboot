package com.example.demo.controller;

import com.example.demo.model.Todo;
import com.example.demo.service.TodoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/todos")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    // --- Веб-интерфейс: возвращает HTML-шаблон с задачами ---
    @GetMapping("/web")
    public String showTodoList(Model model) {
        List<Todo> todos = todoService.getAllTodos();
        model.addAttribute("todos", todos);
        return "todos";  // thymeleaf-шаблон todos.html
    }

    // --- API: возвращает список задач в JSON ---
    @GetMapping
    @ResponseBody
    public List<Todo> getAllTodos() {
        return todoService.getAllTodos();
    }

    // --- API: добавление новой задачи ---
    @PostMapping
    @ResponseBody
    public Todo addTodo(@RequestBody Todo todo) {
        return todoService.addTodo(todo);
    }

    // --- API: обновление статуса задачи ---
    @PatchMapping("/{id}")
    @ResponseBody
    public ResponseEntity<Todo> updateTodoStatus(@PathVariable int id, @RequestBody Map<String, Object> updates) {
        if (!updates.containsKey("done")) {
            return ResponseEntity.badRequest().build();
        }
        boolean done = (Boolean) updates.get("done");
        Todo updatedTodo = todoService.updateStatus(id, done);
        if (updatedTodo == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedTodo);
    }

    // --- API: удаление задачи ---
    @DeleteMapping("/{id}")
    @ResponseBody
    public ResponseEntity<Void> deleteTodo(@PathVariable int id) {
        todoService.deleteTodo(id);
        return ResponseEntity.ok().build();
    }


    @PutMapping("/{id}/edit")
    @ResponseBody
    public ResponseEntity<Todo> updateTodoDetails(
            @PathVariable int id,
            @RequestBody Map<String, String> updates) {

        String title = updates.get("title");
        String description = updates.get("description");

        if (title == null || description == null) {
            return ResponseEntity.badRequest().build();
        }

        try {
            Todo todo = todoService.updateDetails(id, title, description);
            return ResponseEntity.ok(todo);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // --- API: получение задачи по ID ---
    @GetMapping("/{id}")
    @ResponseBody
    public ResponseEntity<Todo> getTodoById(@PathVariable int id) {
        try {
            Todo todo = todoService.getTodoById(id);
            return ResponseEntity.ok(todo);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }


}
