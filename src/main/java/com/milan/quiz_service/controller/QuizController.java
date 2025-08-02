package com.milan.quiz_service.controller;


import com.milan.quiz_service.Service.QuizService;
import com.milan.quiz_service.dto.QuestionDTO;
import com.milan.quiz_service.dto.QuizDTO;
import com.milan.quiz_service.dto.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {
    @Autowired
    private QuizService quizService;
    @GetMapping("health-check")
    private  String health(){
        return "Ok";
    }
    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestBody QuizDTO quizDTO){
        try{
            quizService.createQuiz(quizDTO.getCategoryName(),quizDTO.getNumQuestions(),quizDTO.getTitle());
            return new ResponseEntity<>(HttpStatus.CREATED);
        }catch (Exception e){
            return  new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionDTO>> getQuizQuestions(@PathVariable Integer id){
        return quizService.getQuizQuestions(id);
    }
    // QuizController.java
    @PostMapping("submit/{id}")
    public ResponseEntity<?> submitQuiz(@PathVariable Integer id,@RequestBody List<Response> response) {
        return new ResponseEntity<>(quizService.calculateScore(id,response),HttpStatus.OK);
    }
}
