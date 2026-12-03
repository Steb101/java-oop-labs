package labs.lab3;

import java.util.ArrayList;

public class Graduate extends Student {

    public Graduate(String name, int id, ArrayList<Integer> coursesTaken) {
        super(name, id, coursesTaken);
    }

    @Override
    public boolean addCourse(int course) {
        if (!this.checkCourseAlreadyTaken(course)) {
            this.addToStudyList(course);
            return true;
        }
        return false;
    }

    @Override
    public boolean dropCourse(int course) {
        if (this.isCourseInStudyList(course)) {
            this.removeFromStudyList(course);
            return true;
        }
        return false;
    }
}