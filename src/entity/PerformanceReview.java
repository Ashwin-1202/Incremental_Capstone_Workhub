package entity;

import java.time.LocalDate;

public class PerformanceReview {

    private int reviewID;
    private Employee employee;
    private Employee reviewer;
    private LocalDate reviewDate;
    private int rating;
    private String comments;

    public PerformanceReview() { }

    public PerformanceReview(int reviewID, Employee employee, Employee reviewer,
                             LocalDate reviewDate, int rating, String comments) {
        this.reviewID = reviewID;
        this.employee = employee;
        this.reviewer = reviewer;
        setReviewDate(reviewDate);
        setRating(rating);
        this.comments = comments;
    }

    public int getReviewID() { return reviewID; }
    public void setReviewID(int reviewID) { this.reviewID = reviewID; }

    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }

    public Employee getReviewer() { return reviewer; }
    public void setReviewer(Employee reviewer) { this.reviewer = reviewer; }

    public LocalDate getReviewDate() { return reviewDate; }
    public void setReviewDate(LocalDate reviewDate) { this.reviewDate = reviewDate; }

    public int getRating() { return rating; }
    public void setRating(int rating) {
        if (rating < 1 || rating > 5)
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        this.rating = rating;
    }

    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }

    public void submit() {
        this.reviewDate = LocalDate.now();
        // TODO Sprint 3: persist via service
    }

    @Override
    public String toString() {
        return "PerformanceReview{id=" + reviewID + ", emp="
                + (employee != null ? employee.getEmployeeID() : "?")
                + ", rating=" + rating + ", date=" + reviewDate + "}";
    }
}