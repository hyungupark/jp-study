package org.jp.todo.controller;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jp.todo.dto.TodoDTO;
import org.jp.todo.dto.TodoInsertInDTO;
import org.jp.todo.dto.TodoOutDTO;
import org.jp.todo.dto.TodoSearchInDTO;
import org.jp.todo.services.TodoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todo")
@RequiredArgsConstructor
public class TodoController {

    private final TodoService todoService;

    /**********************************
     ******       C:INSERT       ******
     **********************************/
    @Schema(name = "INSERT TODO")
    @PostMapping("/inert")
    public String insertIdData(@Valid @RequestBody TodoInsertInDTO insertDTO) {
        return this.todoService.insertTodoById(insertDTO);
    }

    /**********************************
     ******       R:SELECT       ******
     **********************************/
    @GetMapping
    public List<TodoOutDTO> getTodoList(
            @ModelAttribute TodoSearchInDTO searchInDTO
    ) {
        List<TodoDTO> todoList = this.todoService.getTodoList(searchInDTO);
        return todoList.stream()
                .map((todoDTO ->
                        TodoOutDTO
                                .builder()
                                .id(todoDTO.getId())
                                .title(todoDTO.getTitle())
                                .content(todoDTO.getContent())
                                .completed(todoDTO.isCompleted())
                                .categoryName(todoDTO.getCategoryName())
                                .createAt(todoDTO.getCreatedAt())
                                .build()
                )).toList();
    }

    @GetMapping("/{id}")
    public TodoDTO getTodoById(@PathVariable("id") Integer id) {
        return this.todoService.getIdData(id);
    }

    /**********************************
     ******       U:UPDATE       ******
     **********************************/
    @Schema(name = "UPDATE TODO STATUS")
    @PutMapping("/update")
    public String updateTodoById(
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

    /**********************************
     ******       D:DELETE       ******
     **********************************/
    @Schema(name = "DELETE TODO")
    @DeleteMapping("/delete/{id}")
    public String deleteTodoById(@PathVariable("id") Integer id) {
        return this.todoService.deleteTodoById(id);
    }


}
