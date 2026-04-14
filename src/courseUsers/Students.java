package courseUsers;

import CourseCollections.CourseDetails;

public class Students {
    private String studentName;
    private int studentID;
    private CourseDetails assignedCourses;
    public Students(){

    }
    public Students(String studentName,int studentID){
        this.studentID = studentID;
        this.studentName = studentName;
    }
    public Students(String studentName, int studentID, CourseDetails course){
        this.studentID = studentID;
        this.studentName = studentName;
        this.assignedCourses = course;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public CourseDetails getAssignedCourses() {
        return assignedCourses;
    }

    public void setAssignedCourses(CourseDetails assignedCourses) {
        this.assignedCourses = assignedCourses;
    }

    public void showStudentsDetails(){
        System.out.println("\nStudent Details : \n");
        System.out.println(" Student Name : "+getStudentName()+"\n Student ID :"+getStudentID()+"\n Selected Course : "+assignedCourses.getCourseName());
    }
}
