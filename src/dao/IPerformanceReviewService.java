package dao;

import entity.PerformanceReview;
import exception.DatabaseOperationException;
import java.util.List;

public interface IPerformanceReviewService {
    PerformanceReview getPerformanceReviewById(int performanceReviewId) throws DatabaseOperationException;
    List<PerformanceReview> getAllPerformanceReviews() throws DatabaseOperationException;
    void addPerformanceReview(PerformanceReview performanceReviewData) throws DatabaseOperationException;
    void updatePerformanceReview(PerformanceReview performanceReviewData) throws DatabaseOperationException;
    void deletePerformanceReview(int performanceReviewId) throws DatabaseOperationException;
    void submitReview(int reviewId) throws DatabaseOperationException;
}