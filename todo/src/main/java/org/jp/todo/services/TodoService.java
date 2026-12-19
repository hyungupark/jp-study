package org.jp.todo.services;

import org.jp.todo.dto.TodoDTO;
import org.jp.todo.dto.TodoInsertInDTO;
import org.jp.todo.dto.TodoSearchInDTO;

import java.util.List;

public interface TodoService {

    List<TodoDTO> getTodoList(TodoSearchInDTO todoSearchInDTO);

    TodoDTO getIdData(Integer id);

    String deleteTodoById(Integer id);

    String updateTodoById(TodoDTO tododto);

    String updateTodoByCategoryId(TodoDTO tododto);

    String insertTodoById(TodoInsertInDTO insertDTO);

}
