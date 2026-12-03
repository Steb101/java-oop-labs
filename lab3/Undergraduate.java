package labs.lab3;

import java.util.ArrayList;
import java.util.Collections;

public class Undergraduate extends Student {
    private int dropTokens = 2;

    public Undergraduate(String name, int id, ArrayList<Integer> coursesTaken) {
        super(name, id, coursesTaken);
    }

    @Override
    public boolean addCourse(int course) {
        if (this.getStudyingCourses().size() < 2 && !this.checkCourseAlreadyTaken(course)
                && (this.getCoursesCompleted().isEmpty() || this.getMaxCourseTaken() + 2 >= course)) {
            this.addToStudyList(course);
            return true;
        }
        return false;
    }

    @Override
    public boolean dropCourse(int course) {
        if (dropTokens > 0 && this.isCourseInStudyList(course)) {
            this.removeFromStudyList(course);
            dropTokens--;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return super.toString() + "\ndrop token: " + this.dropTokens;
    }
}