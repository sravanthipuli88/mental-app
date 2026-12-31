package com.sco.mental.assessment.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sco.mental.assessment.entity.AssessmentAnswer;

import java.util.List;
import java.util.Optional;

@Repository
public interface AssessmentAnswerRepository
        extends JpaRepository<AssessmentAnswer, Long> {

    // Find all answers for an assessment
    List<AssessmentAnswer> findByAssessmentId(Long assessmentId);

    // Find an answer by assessment ID and question number
    Optional<AssessmentAnswer> findByAssessmentIdAndQuestionNumber(
            Long assessmentId,
            Integer questionNumber
    );

    // Find all answers by question number
    List<AssessmentAnswer> findByQuestionNumber(Integer questionNumber);

    // Delete all answers for an assessment
    void deleteByAssessmentId(Long assessmentId);

    // Check whether an answer exists for an assessment and question
    boolean existsByAssessmentIdAndQuestionNumber(
            Long assessmentId,
            Integer questionNumber
    );
}
