package application.util;

import application.model.Feedback;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Utility class acting as an in-memory data store for all
 * feedback entries submitted during the current session.
 * All methods are static — no instantiation is required.
 */
public class FeedbackStore {

    //  Backing store
    /** Master list holding every submitted Feedback record. */
    private static final List<Feedback> feedbackList = new ArrayList<>();

    //  Write operations 

    /**
     * Appends a new Feedback entry to the store.
     *
     * @param feedback the fully constructed Feedback object to save
     */
    public static void add(Feedback feedback) {
        feedbackList.add(feedback);
    }

    //  Read operations 

    /**
     * Returns a shallow copy of all stored feedback entries.
     * A copy is returned so callers cannot mutate the internal list.
     *
     * @return a new List containing every Feedback record
     */
    public static List<Feedback> getAll() {
        return new ArrayList<>(feedbackList); // defensive copy
    }

    /**
     * Searches feedback entries by keyword (case-insensitive).
     * Matches against student ID, student name, and course ID.
     *
     * @param keyword the search term entered by the user
     * @return a List of Feedback records that match the keyword
     */
    public static List<Feedback> search(String keyword) {
        String kw = keyword.trim().toLowerCase(); // normalise for comparison

        return feedbackList.stream()
                .filter(f -> f.getStudentId().toLowerCase().contains(kw)   // match student ID
                          || f.getCourseId().toLowerCase().contains(kw)    // match course ID
                          || f.getStudentName().toLowerCase().contains(kw) // match student name
                )
                .collect(Collectors.toList());
    }

    // Aggregation

    /**
     * Calculates the average rating across all stored feedback entries.
     * Returns 0.0 if the store is empty to avoid division by zero.
     *
     * @return the mean rating as a double, or 0.0 if no entries exist
     */
    public static double getAverageRating() {
        // Guard: return 0.0 immediately if there is nothing to average
        if (feedbackList.isEmpty()) return 0.0;

        return feedbackList.stream()
                .mapToInt(Feedback::getRating) // extract int rating from each entry
                .average()                     // compute the mean
                .orElse(0.0);                  // fallback (should never trigger after isEmpty check)
    }
}