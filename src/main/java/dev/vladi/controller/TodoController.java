package dev.vladi;

import dev.vladi.entity.Todo;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController // bean
@Slf4j
@RequestMapping("todo")
public class TodoController {

    private static final Logger log = LoggerFactory.getLogger(TodoController.class);
    @Autowired
    private TodoService todoService;


    // CREATING a todo by title, description and isCompleted
    @PostMapping("/create")
    ResponseEntity<Todo> createUser(@RequestBody Todo todo) {

        return new ResponseEntity<>(todoService.createTodo(todo), HttpStatus.CREATED);
    }


    // GETTING all todo
    @GetMapping
    ResponseEntity<List<Todo>> getTodos() {
        return new ResponseEntity<List<Todo>>(todoService.getTodos(), HttpStatus.OK);
    }


    // GETTING a individual todo by ID
    @GetMapping("/{id}")
    ResponseEntity<Todo> getTodoById(@PathVariable long id) {

        try {
            Todo getTodo = todoService.getTodoById(id);
            return new ResponseEntity<>(getTodo, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>((HttpHeaders) null, HttpStatus.NOT_FOUND);
        }
    }

    // UPDATE todo
    @PutMapping
    ResponseEntity<Todo> updateTodoById(@RequestBody Todo todo) {

        return new ResponseEntity<Todo>(todoService.updateTodo(todo), HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    void deleteTodoById(@PathVariable("id") Long id) {

        todoService.deleteTodoById(id);
    }

//    @DeleteMapping("delete")


}
