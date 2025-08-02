package com.milan.quiz_service.Service;


import com.milan.quiz_service.Entity.Quiz;
import com.milan.quiz_service.Repository.QuizRepo;
import com.milan.quiz_service.dto.QuestionDTO;
import com.milan.quiz_service.dto.Response;
import com.milan.quiz_service.feign.QuizInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    @Autowired
    private QuizRepo quizRepo;

    @Autowired
    private QuizInterface quizInterface;

    public void createQuiz(String category, int numQ, String title) {
        List<Integer> questions = quizInterface.getQuestionForQuiz(category,numQ).getBody();

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questions);
        quizRepo.save(quiz);

    }

    public ResponseEntity<List<QuestionDTO>> getQuizQuestions(Integer id) {
        Optional<Quiz> quiz = quizRepo.findById(id);
        List<Integer> questionIds = quiz.get().getQuestionIds();

        quizInterface.getQuestionsFromId(questionIds);

        ResponseEntity<List<QuestionDTO>> questions = quizInterface.getQuestionsFromId(questionIds);
        return questions;
    }

    public ResponseEntity<Integer> calculateScore(Integer id, List<Response> responses) {
        ResponseEntity <Integer> score =quizInterface.getScore(responses);
        return score;
    }
}

