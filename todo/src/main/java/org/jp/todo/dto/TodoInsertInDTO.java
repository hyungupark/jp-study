package org.jp.todo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TodoInsertInDTO {

    @Schema(title = "TODO 제목")
    private String title;

    @Schema(title = "TODO 내용")
    private String content;

    @Schema(title = "TODO 분류")
    private int categoryId;

}
