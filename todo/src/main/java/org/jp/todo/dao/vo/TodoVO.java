package org.jp.todo.dao.vo;

import lombok.Getter;
import lombok.Setter;
import org.jp.todo.dto.TodoDTO;

import java.time.LocalDateTime;

@Getter
@Setter
public class TodoVO {

    private int id;

    private String title;

    private String content;

    private boolean completed;

    private LocalDateTime createdAt;

    private int categoryId;

    private String categoryName;

    public TodoDTO toDto() {
        return TodoDTO
                .builder()
                .id(this.id)
                .title(this.title)
                .content(this.content)
                .completed(this.completed)
                .createdAt(this.createdAt)
                .categoryId(this.categoryId)
                .categoryName(this.categoryName)
                .build();
    }

}
