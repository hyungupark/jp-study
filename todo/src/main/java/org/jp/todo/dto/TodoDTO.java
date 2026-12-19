package org.jp.todo.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class TodoDTO {

    private int id;

    private String title;

    private String content;

    private boolean completed;

    private LocalDateTime createdAt;

    private int categoryId;

    private String categoryName;

}
