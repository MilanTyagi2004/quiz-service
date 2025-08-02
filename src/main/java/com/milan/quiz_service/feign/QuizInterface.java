package com.milan.quiz_service.feign;

import com.milan.quiz_service.dto.QuestionDTO;
import com.milan.quiz_service.dto.Response;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient("QUESTION-SERVICE")
public interface QuizInterface {
    @GetMapping("question/add")
    public ResponseEntity<List<Integer>>
    getQuestionForQuiz(@RequestParam String category,
                       @RequestParam Integer numQuestions);
//   getQuestions(Question id)

    @PostMapping("question/getQuestions")
    public ResponseEntity<List<QuestionDTO>> getQuestionsFromId(@RequestBody List<Integer> questionIds);

//    get score

    @PostMapping("question/getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses);

}
