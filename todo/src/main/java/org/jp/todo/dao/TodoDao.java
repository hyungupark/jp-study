package org.jp.todo.dao;

import org.apache.ibatis.annotations.Mapper;
import org.jp.todo.dao.vo.TodoVO;
import org.jp.todo.dto.TodoDTO;
import org.jp.todo.dto.TodoInsertInDTO;
import org.jp.todo.dto.TodoSearchInDTO;

import java.util.List;

@Mapper
public interface TodoDao {

    List<TodoVO> selectTodoList(TodoSearchInDTO todoSearchInDTO);

    TodoVO selectTodoById(Integer id);

    int selectCategoryID(int id);

    int deleteTodoById(Integer id);

    int insertTodoById(TodoInsertInDTO insertDTO);

    int updateTodoById(TodoDTO tododto);

    int updateTodoByCategoryId(TodoDTO tododto);

}
