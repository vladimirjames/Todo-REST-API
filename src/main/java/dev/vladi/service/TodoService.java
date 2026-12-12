package dev.vladi;
import dev.vladi.entity.Todo;
import dev.vladi.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

// Bean
@Service
public class TodoService {

    // Autowire -> Spring itself creates objects and manages it, but inorder to work,
    // the class must be of Bean
    @Autowired
    private TodoRepository todoRepository;


    // CREATE
    public Todo createTodo(Todo todo) {

        return todoRepository.save(todo);// save() -> used to create

    }

    // READ BY ID
    public Todo getTodoById(Long id) {

        return todoRepository.findById(id).orElseThrow(()->new RuntimeException("Todo not found!"));

    }

    // READ ALL
    public List<Todo> getTodos() {

        return todoRepository.findAll();
    }

    // UPDATE by ID
    public Todo updateTodo(Todo todo) {

        return todoRepository.save(todo);
    }

    // DELETE by ID
    public void deleteTodoById(Long id) {

        todoRepository.delete(getTodoById(id));
    }

    // DELETE
    public void deleteTodo(Todo todo) {

        todoRepository.delete(todo);
    }



}


