package org.jp.todo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class TodoSearchInDTO {

    @Schema(title = "TODO 번호")
    private int id;

    @Schema(title = "TODO 제목")
    private String title;

    @Schema(title = "TODO 완성여부")
    private boolean completed;

    @Schema(title = "TODO 생성일자")
    private LocalDateTime createdAt;

    @Schema(title = "TODO 분류")
    private int categoryId;

}
