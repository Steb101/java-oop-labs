package labs.lab3;

import java.util.ArrayList;
import java.util.List;

public abstract class Student {

    private String fullName;
    private int studentId;
    private List<Integer> coursesCompleted;
    protected List<Integer> studyingCourses;

    public Student(String studentName, int studentNumber, ArrayList<Integer> coursesCompleted) {
        this.fullName = studentName;
        this.studentId = studentNumber;
        this.coursesCompleted = new ArrayList<>(coursesCompleted);
        this.studyingCourses = new ArrayList<>();
    }

    public abstract boolean addCourse(int courseId);
    public abstract boolean dropCourse(int courseId);

    protected boolean checkCourseAlreadyTaken(int courseId) {
        return coursesCompleted.contains(courseId) || studyingCourses.contains(courseId);
    }

    protected boolean isCourseInStudyList(int courseId) {
        return studyingCourses.contains(courseId);
    }

    protected void addToStudyList(int courseId) {
        this.studyingCourses.add(courseId);
    }

    protected void removeFromStudyList(int courseId) {
        this.studyingCourses.remove(Integer.valueOf(courseId));
    }

    protected int getMaxCourseTaken() {
        return coursesCompleted.stream().mapToInt(i -> i).max().orElse(0);
    }

    public String getFullName() {
        return this.fullName;
    }

    public int getStudentId() {
        return this.studentId;
    }

    public List<Integer> getCoursesCompleted() {
        return this.coursesCompleted;
    }

    public List<Integer> getStudyingCourses() {
        return this.studyingCourses;
    }

    @Override
    public String toString() {
        return fullName + " " + studentId + "\ncourses completed: " + coursesCompleted.toString() + "\ncurrent study list: " + studyingCourses.toString();
    }
}