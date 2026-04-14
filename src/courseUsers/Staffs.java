package courseUsers;

import CourseCollections.CourseDetails;

import java.util.ArrayList;
import java.util.List;

public class Staffs {
    private String staffName;
    private int staffID;
    private List<CourseDetails> assignedCourses;

    public Staffs(){
        assignedCourses = new ArrayList<>();
    }

    public Staffs(String staffName, int staffID, List<CourseDetails> assignedCourses) {
        this.staffName = staffName;
        this.staffID = staffID;
        this.assignedCourses = assignedCourses;
    }

    public String getStaffName() {
        return staffName;
    }

    public void setStaffName(String staffName) {
        this.staffName = staffName;
    }

    public int getStaffID() {
        return staffID;
    }

    public void setStaffID(int staffID) {
        this.staffID = staffID;
    }

    public List<CourseDetails> getAssignedCourses() {
        return assignedCourses;
    }

    public void setAssignedCourses(List<CourseDetails> assignedCourses) {
        this.assignedCourses = assignedCourses;
    }

    public void setAssignCourse(CourseDetails course){
        assignedCourses.add(course);
    }


}
