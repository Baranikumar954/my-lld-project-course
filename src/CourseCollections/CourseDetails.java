package CourseCollections;

import EnumPackage.CourseStatus;
import courseUsers.Staffs;
import courseUsers.Students;

import java.util.ArrayList;
import java.util.List;

public class CourseDetails {
    private String courseName;
    private int courseID;
    private int courseDuration;
    private Staffs assignedStaff;
    private CourseStatus courseStatus;
    private List<Students> studentsList;

    public CourseDetails(String courseName, int courseID, int courseDuration, CourseStatus courseStatus, Staffs staff, List<Students> studentsList) {
        this.courseName = courseName;
        this.courseID = courseID;
        this.assignedStaff = staff;
        this.courseDuration = courseDuration;
        this.courseStatus = courseStatus;
        this.studentsList = studentsList;
    }

    public CourseDetails() {
        studentsList = new ArrayList<>();
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getCourseID() {
        return courseID;
    }

    public void setCourseID(int courseID) {
        this.courseID = courseID;
    }

    public int getCourseDuration() {
        return courseDuration;
    }

    public void setCourseDuration(int courseDuration) {
        this.courseDuration = courseDuration;
    }

    public Staffs getAssignedStaff() {
        return assignedStaff;
    }

    public void setAssignedStaff(Staffs assignedStaff) {
        this.assignedStaff = assignedStaff;
    }

    public CourseStatus getCourseStatus() {
        return courseStatus;
    }

    public void setCourseStatus(CourseStatus courseStatus) {
        this.courseStatus = courseStatus;
    }

    public List<Students> getStudentsList() {
        return studentsList;
    }

    public void setStudentsList(List<Students> studentsList) {
        this.studentsList = studentsList;
    }
    public void addStudentList(Students std){
        this.studentsList.add(std);
    }
}
