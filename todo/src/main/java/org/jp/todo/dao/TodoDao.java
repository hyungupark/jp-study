package org.jp.todo.dao;

import org.apache.ibatis.annotations.Mapper;
import org.jp.todo.dao.vo.TodoVO;
import org.jp.todo.dto.TodoDTO;

import java.util.List;

@Mapper
public interface TodoDao {

    List<TodoVO> selectTodoList();

    TodoVO selectTodoById(Integer id);

    int selectCategoryID(TodoDTO tododto);

    int deleteTodoById(Integer id);

    int insertTodoById(TodoDTO tododto);

    int updateTodoById(TodoDTO tododto);

    int updateTodoByCategoryId(TodoDTO tododto);
}
