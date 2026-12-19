package org.jp.todo.services;

import lombok.RequiredArgsConstructor;
import org.jp.todo.dao.TodoDao;
import org.jp.todo.dao.vo.TodoVO;
import org.jp.todo.dto.TodoDTO;
import org.jp.todo.dto.TodoInsertInDTO;
import org.jp.todo.dto.TodoSearchInDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoServiceImpl implements TodoService {

    private final TodoDao todoDao;

    @Override
    public List<TodoDTO> getTodoList(TodoSearchInDTO todoSearchInDTO) {
        return todoDao.selectTodoList(todoSearchInDTO)
                .stream()
                .map(TodoVO::toDto)
                .toList();
    }

    @Override
    public TodoDTO getIdData(Integer id) {
        return todoDao.selectTodoById(id).toDto();
    }

    @Override
    public String deleteTodoById(Integer id) {
        int effectedRow = todoDao.deleteTodoById(id);
        if (effectedRow > 0) {
            return "Data has been deleted " + id;
        }
        return "No data has been deleted";
    }

    @Override
    public String updateTodoById(TodoDTO tododto) {
        int effectedRow = todoDao.updateTodoById(tododto);
        if (effectedRow > 0) {
            return "Data has been updated " + tododto.getId();
        }
        return "No data has been updated";
    }

    @Override
    public String updateTodoByCategoryId(TodoDTO tododto) {
        int effectedRow = todoDao.updateTodoByCategoryId(tododto);
        if (effectedRow > 0) {
            return "Data has been updated " + tododto.getId();
        }
        return "No data has been updated";
    }

    @Override
    public String insertTodoById(TodoInsertInDTO insertDTO) {
        int num = todoDao.selectCategoryID(insertDTO.getCategoryId());

        if (num > 0) {
            int effectRow = todoDao.insertTodoById(insertDTO);
            if (effectRow > 0) {
                return "Data has been created";
            }
        } else if (num == 0) {
            return "The Category ID don't exist";
        }
        return "Data has been not created";
    }

}
