package com.milan.quiz_service.dto;


import lombok.Data;

@Data
public class QuizDTO {
    private String categoryName;
    private int numQuestions;
    private String title;
}
