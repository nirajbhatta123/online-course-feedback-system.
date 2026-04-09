package application.model;

/**
 * Model class representing a single piece of course feedback
 * submitted by a student.
 * Stores all relevant details: student info, course, rating, and comments.
 */
public class Feedback {

    //  Fields
    private String studentId;    // Unique identifier for the student
    private String studentName;  // Full name of the student
    private String courseId;     // Identifier of the course being reviewed
    private int    rating;       // Numeric rating given by the student (1–5)
    private String comments;     // Optional written feedback from the student

    /**
     * Constructs a fully populated Feedback record.
     *
     * @param studentId   the unique ID of the student
     * @param studentName the full name of the student
     * @param courseId    the ID of the course being rated
     * @param rating      the numeric rating (1 = lowest, 5 = highest)
     * @param comments    any additional written comments from the student
     */
    public Feedback(String studentId, String studentName,
                    String courseId, int rating, String comments) {
        this.studentId   = studentId;
        this.studentName = studentName;
        this.courseId    = courseId;
        this.rating      = rating;
        this.comments    = comments;
    }

    // getters 

    /** @return the student's unique ID */
    public String getStudentId()   { return studentId; }

    /** @return the student's full name */
    public String getStudentName() { return studentName; }

    /** @return the ID of the course that was rated */
    public String getCourseId()    { return courseId; }

    /** @return the numeric rating (1–5) given by the student */
    public int    getRating()      { return rating; }

    /** @return the written comments provided by the student */
    public String getComments()    { return comments; }

    //  Object overrides 

    /**
    
     * @return formatted string containing all feedback fields
     */
    @Override
    public String toString() {
        return String.format(
            "ID: %s | Name: %s | Course: %s | Rating: %d | Comments: %s",
            studentId, studentName, courseId, rating, comments
        );
    }
}