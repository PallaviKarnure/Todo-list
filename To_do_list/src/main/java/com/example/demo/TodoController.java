package com.example.demo;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
public class TodoController {

	    private final TodoRepository todoRepository;

	    public TodoController(TodoRepository todoRepository) {
	        this.todoRepository = todoRepository;
	    }

	    // Create a new Todo
	    @PostMapping("/todos")
	    public ResponseEntity<Todos> createTodo(@RequestBody Todos todo) {
	        Todos saved = todoRepository.save(todo);
	        return new ResponseEntity<>(saved, HttpStatus.CREATED);
	    }

	    // Read all Todos
	    @GetMapping("/getalltodos")
	    public ResponseEntity<List<Todos>> getAllTodos() {
	        List<Todos> todos = todoRepository.findAll();
	        return new ResponseEntity<>(todos, HttpStatus.OK);
	    }

	    // Read Todo by ID
	    @GetMapping("/gettodosby/{id}")
	    public ResponseEntity<Todos> getTodoById(@PathVariable Long id) {
	        return todoRepository.findById(id)
	                .map(todo -> new ResponseEntity<>(todo, HttpStatus.OK))
	                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
	    }

	    // Update Todos 
	    @PutMapping("/updatetodosby/{id}")
	    public ResponseEntity<Todos> updateTodo(
	            @PathVariable Long id,
	            @RequestBody Todos todoDetails) {

	        return todoRepository.findById(id)
	                .map(todos -> {
	                    todos.setDescription(todoDetails.getDescription());
	                    todos.setDueDate(todoDetails.getDueDate());
	                    todos.setStatus(todoDetails.getStatus());
	                    Todos updated = todoRepository.save(todos);
	                    return new ResponseEntity<>(updated, HttpStatus.OK);
	                })
	                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
	    }

	    // Delete Todo
	    @DeleteMapping("/todos/{id}")
	    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
	        return todoRepository.findById(id)
	                .map(todo -> {
	                    todoRepository.delete(todo);
	                    return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	                })
	                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
	    }
	}

