import CourseCollections.CourseDetails;
import EnumPackage.CourseStatus;
import courseUsers.Staffs;
import courseUsers.Students;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner ip  = new Scanner(System.in);
        CourseDetails pythonCourse =  new CourseDetails();
        CourseDetails javaCourse = new CourseDetails();
        for(int i = 0; i < 2; i++) {
            CourseDetails temp = new CourseDetails();

            System.out.println("Enter course name:");
            String courseName = ip.nextLine();

            System.out.println("Enter course ID:");
            int courseID = ip.nextInt();

            System.out.println("Enter course duration:");
            int courseDuration = ip.nextInt();
            ip.nextLine(); // ✅ FIX: consume leftover newline

            temp.setCourseName(courseName);
            temp.setCourseID(courseID);
            temp.setCourseDuration(courseDuration);
            temp.setCourseStatus(CourseStatus.REGISTERED);

            if(i == 0){
                pythonCourse = temp;
            } else {
                javaCourse = temp;
            }
        }

        System.out.println("Enter Staff Details : ");

        Staffs pyStaff = new Staffs();
        Staffs java_py_Staff = new Staffs();

        for(int i = 0; i < 2; i++) {
            Staffs staff = new Staffs();

            System.out.println("Enter Staff Name : ");
            String staffName = ip.nextLine();

            System.out.println("Enter Staff ID : ");
            int staffID = ip.nextInt();
            ip.nextLine();

            staff.setStaffName(staffName);
            staff.setStaffID(staffID);

            if(i == 0){
                pyStaff = staff;
            } else {
                java_py_Staff = staff;
            }
        }

        pythonCourse.setAssignedStaff(pyStaff);
        javaCourse.setAssignedStaff(java_py_Staff);

        pyStaff.setAssignCourse(pythonCourse);
        java_py_Staff.setAssignCourse(javaCourse);
        java_py_Staff.setAssignCourse(pythonCourse);
        System.out.println("Enter the number of Students : ");
        int size = ip.nextInt();
        ip.nextLine(); // ✅ VERY IMPORTANT

        List<Students> studentsList = new ArrayList<>();
        for(int j = 0; j < size; j++){
            Students s = new Students();
            studentsList.add(s);
        }

        int i = 0;
        while(i < size){
            Students temp = studentsList.get(i);

            System.out.println("Enter Student Name : ");
            String studentName = ip.nextLine();

            System.out.println("Enter Student ID : ");
            int studentID = ip.nextInt();
            ip.nextLine(); // ✅ FIX

            temp.setStudentID(studentID);
            temp.setStudentName(studentName);

            System.out.println("\nEnter Course you want to join :\n1.Python\n2.Java\n ");
            int choice = ip.nextInt();
            ip.nextLine(); // ✅ FIX

            if(choice == 1){
                pythonCourse.addStudentList(temp);
                CourseDetails t = pythonCourse;
                t.setCourseStatus(CourseStatus.ENROLLED);
                temp.setAssignedCourses(t);
            } else if(choice == 2){
                javaCourse.addStudentList(temp);
                CourseDetails t = javaCourse;
                t.setCourseStatus(CourseStatus.ENROLLED);
                temp.setAssignedCourses(t);
            } else {
                System.out.println("Invalid choice");
            }

            i++;
        }

        System.out.println("Students Details are : \n");
        for(int j=0;j<size;j++){
            studentsList.get(j).showStudentsDetails();
        }


    }
}