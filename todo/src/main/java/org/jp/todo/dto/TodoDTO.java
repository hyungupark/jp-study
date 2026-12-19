package org.jp.todo.dto;

import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;

@Getter
@Setter
public class TodoDTO {

    private Integer id;

    private String title;

    private String content;

    private Boolean completed;

    private Timestamp createdAt;

    private Integer categoryId;

    private String name;

}
