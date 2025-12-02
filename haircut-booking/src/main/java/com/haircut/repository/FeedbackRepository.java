package com.haircut.repository;

import com.haircut.model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {

    List<Feedback> findByUserId(Long userId);

    List<Feedback> findByType(Feedback.FeedbackType type);

    List<Feedback> findByStatus(Feedback.FeedbackStatus status);

    List<Feedback> findByUserIdAndStatus(Long userId, Feedback.FeedbackStatus status);

    List<Feedback> findByAdminId(Long adminId);
}