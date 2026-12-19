package org.jp.todo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class TodoOutDTO {

    @Schema(title = "TODO 번호")
    private int id;

    @Schema(title = "TODO 제목")
    private String title;

    @Schema(title = "TODO 내용")
    private String content;

    @Schema(title = "TODO 완료여부")
    private boolean completed;

    @Schema(title = "TODO 분류")
    private String categoryName;

    @Schema(title = "TODO 생성일시")
    private LocalDateTime createAt;

}
