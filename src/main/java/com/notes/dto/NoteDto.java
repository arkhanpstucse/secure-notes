package com.notes.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

public class NoteDto {

    @Data
    public static class Request {
        @NotBlank(message = "Title must not be blank")
        private String title;

        @NotBlank(message = "Content must not be blank")
        private String content;
    }

    @Data
    public static class Response {
        private Long id;
        private String title;
        private String content;
        private String ownerUsername;

        public Response(Long id, String title, String content, String ownerUsername) {
            this.id = id;
            this.title = title;
            this.content = content;
            this.ownerUsername = ownerUsername;
        }
    }
}
