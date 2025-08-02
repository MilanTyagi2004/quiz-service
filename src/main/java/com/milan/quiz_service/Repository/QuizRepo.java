package com.milan.quiz_service.Repository;

import com.milan.quiz_service.Entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;


public interface QuizRepo extends JpaRepository<Quiz,Integer> {

}
