package com.example.demo.service;


import com.example.demo.model.Todo;
import com.example.demo.repository.TodoRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;

@Service
public class TodoService {

    private  final TodoRepository todoRepository;
// консутрктор
    public  TodoService(TodoRepository todoRepository){
        this.todoRepository=todoRepository;
    }
// берем все задачи
    public List<Todo> getAllTodos(){
        return todoRepository.findAll();
    }
// добавляем задачу
    public  Todo addTodo(Todo todo)
    {
        return todoRepository.save(todo);
    }
// удаляем задачу по id
    public void deleteTodo(int id) {
    todoRepository.deleteById(id);
}

// ищем по айди и меняем статус , если нет айдишника такого то обробатываем

    public Todo updateStatus(int id, boolean done) {
        Optional<Todo> existing = todoRepository.findById(id);
        if (existing.isPresent()) {
            Todo todo = existing.get();
            todo.setDone(done);
            return todoRepository.save(todo);
        } else {
            return null; // задача с таким id не найдена
        }
    }
 // выводим ТУДУ по id и чуть что пишем что ее нема
 public Todo getTodoById(int id) {
     return todoRepository.findById(id)
             .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Задача не найдена с id " + id));
 }

 //  Обновляем название и описсание
    public Todo updateDetails(int id, String title, String description) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Задача не найдена"));
        todo.setTitle(title);
        todo.setDescription(description);
        return todoRepository.save(todo);
    }





}
