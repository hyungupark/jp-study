package org.jp.todo.controller;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jp.todo.dto.TodoDTO;
import org.jp.todo.services.TodoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todo")
@RequiredArgsConstructor
public class TodoController {

    private final TodoService todoService;

    @GetMapping
    public List<TodoDTO> getAllData() {
        return this.todoService.getAllData();
    }

    @GetMapping("/{id}")
    public TodoDTO getIdData(@PathVariable("id") Integer id) {
        return this.todoService.getIdData(id);
    }

    @Schema(name = "DELETE TODO")
    @DeleteMapping("/delete/{id}")
    public String deleteIdData(@PathVariable("id") Integer id) {
        return this.todoService.deleteTodoById(id);
    }

    @Schema(name = "INSERT TODO")
    @PostMapping("/inert")
    public String insertIdData(@Valid @RequestBody TodoDTO tododto) {
        return this.todoService.insertTodoById(tododto);
    }

    @Schema(name = "UPDATE TODO STATUS")
    @PutMapping("/update")
    public String updateIdData(
            @RequestBody TodoDTO tododto
    ) {
        return this.todoService.updateTodoById(tododto);
    }

    @Schema(name = "UPDATE CATEGORY ID")
    @PutMapping("/updateCategory")
    public String updateTodoByCategoryId(
            @RequestBody TodoDTO tododto
    ) {
        return this.todoService.updateTodoByCategoryId(tododto);
    }

}
