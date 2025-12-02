package com.haircut.service;

import com.haircut.model.Feedback;
import com.haircut.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    public List<Feedback> getAllFeedbacks() {
        return feedbackRepository.findAll();
    }

    public Optional<Feedback> getFeedbackById(Long id) {
        return feedbackRepository.findById(id);
    }

    public Feedback saveFeedback(Feedback feedback) {
        return feedbackRepository.save(feedback);
    }

    public void deleteFeedback(Long id) {
        feedbackRepository.deleteById(id);
    }

    public List<Feedback> getFeedbacksByUserId(Long userId) {
        return feedbackRepository.findByUserId(userId);
    }

    public List<Feedback> getFeedbacksByType(Feedback.FeedbackType type) {
        return feedbackRepository.findByType(type);
    }

    public List<Feedback> getFeedbacksByStatus(Feedback.FeedbackStatus status) {
        return feedbackRepository.findByStatus(status);
    }

    public List<Feedback> getPendingFeedbacks() {
        return feedbackRepository.findByStatus(Feedback.FeedbackStatus.PENDING);
    }

    public Feedback respondToFeedback(Long feedbackId, String response, Long adminId) {
        Optional<Feedback> feedbackOpt = feedbackRepository.findById(feedbackId);
        if (feedbackOpt.isPresent()) {
            Feedback feedback = feedbackOpt.get();
            feedback.setResponse(response);
            feedback.setStatus(Feedback.FeedbackStatus.RESOLVED);
            feedback.setResolvedAt(LocalDateTime.now());
            // Cần set admin (giả sử adminId là id của User có role ADMIN)
            return feedbackRepository.save(feedback);
        }
        return null;
    }

    public List<Feedback> getFeedbacksByAdminId(Long adminId) {
        return feedbackRepository.findByAdminId(adminId);
    }
}