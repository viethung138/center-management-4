package com.example.center_management.dto.response;

import com.example.center_management.domain.entity.Chapter;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class ChapterResponse {

    private Long id;
    private String title;
    private String description;
    private List<LessonResponse> lessons;

    /**
     * Chuyển từ entity Chapter sang ChapterResponse DTO
     */
    public static ChapterResponse fromEntity(Chapter chapter) {
        return ChapterResponse.builder()
                .id(chapter.getId())
                .title(chapter.getTitle())
                .description(chapter.getDescription())
                .lessons(chapter.getLessons() != null
                        ? chapter.getLessons().stream()
                                 .map(LessonResponse::fromEntity)
                                 .toList()
                        : List.of())
                .build();
    }
}
