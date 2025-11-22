package narsing.patil.Stud;


import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc=new Scanner(System.in);
    public static void main(String[] args) {
        boolean flag=false;

        while(!flag){
            System.out.println("----StudentCRUD_Menu--------------");
            System.out.println("1.Add Student");
            System.out.println("2.Update Student");
            System.out.println("3.Delete Student");
            System.out.println("4.getAllList Student");

            System.out.println("----CourseCRUD_Menu---------------");
            System.out.println("5.Add Course");
            System.out.println("6.Update Course");
            System.out.println("7.Delete Course");
            System.out.println("8.getAllList Course");
            System.out.println("9.Exit");
            System.out.print("Enter Your Choice:");
            int choice=sc.nextInt();
            sc.nextLine();   //consume next line
        switch (choice){
            case 1 ->addStudentMenu();
            case 2 ->updateStudentMenu();
            case 3 ->deleteStudentMenu();
            case 4 ->listStudents();
            case 5 ->addcourseMenu();
            case 6 ->updateCourseMenu();
            case 7 ->deleteCourseMenu();
            case 8 ->listCourses();
            case 9 ->flag=true;
            default -> System.out.println("Invalid choice!");
           }
        }
        HibernateUtil.shutdown();
        System.out.println("Application exited.");
    }

  //add student data----------------------------------------------
    private static void addStudentMenu(){
        System.out.print("Enter Student Name:");
        String name=sc.nextLine();
        System.out.print("Enter Student Age:");
        int age=sc.nextInt();
        sc.nextLine();
        Student student=new Student(name,age);
        StudentCRUD.addStudent(student);
    }

 //update student data---------------------------------------------------
 private static void updateStudentMenu(){
     System.out.print("Enter Student ID to update:");
     Long id=sc.nextLong();
     sc.nextLine();
     Student student=StudentCRUD.getStudent(id);
     if(student!=null){
         System.out.print("Enter new name: ");
         student.setName(sc.nextLine());

         System.out.print("Enter new age: ");
         student.setAge(sc.nextInt());
         sc.nextLine();
         StudentCRUD.updateStudent(student);
     }else{
         System.out.println("student record not found with given id");
     }
    }

    //delete student by the id-----------------------------------------------------------
    private  static void  deleteStudentMenu(){
        System.out.print("Enter Student ID to delete: ");
        Long id=sc.nextLong();
        sc.nextLine();
        StudentCRUD.deleteStudent(id);
    }

   ////get list of all student------------------------------------------
    private static void listStudents(){
        List<Student> students=StudentCRUD.getAllStudents();
        if(students!=null){
            students.forEach(System.out::println);
        }
    }

    //add couseMenu data-------------------------------------------------
    private  static void addcourseMenu(){
        System.out.print("Enter the courseName/title:");
        String courseName=sc.nextLine();
        System.out.print("Enter Course Marks:");
        int marks=sc.nextInt();
        sc.nextLine();
        Course course=new Course(courseName,marks);
        CourseCRUD.addCourse(course);
    }

    //updateCourseMenu data--------------------------------
    private static void updateCourseMenu(){
        System.out.print("Enter course ID to update:");
        Long id=sc.nextLong();
        sc.nextLine();
        Course course=CourseCRUD.getCourse(id);
        if(course!=null){
            System.out.print("Enter new courseName: ");
            course.setCourseName(sc.nextLine());
            System.out.print("Enter new Course marks:");
            course.setMarks(sc.nextInt());
            sc.nextLine();
            CourseCRUD.updateCourse(course);
        }else{
            System.out.println("Course with the given id is not found");
        }
    }
    //delete couse menu---------------------------------------------
    private  static void deleteCourseMenu(){
        System.out.print("Enter Course ID to delete: ");
        Long id=sc.nextLong();
        sc.nextLine();
        CourseCRUD.deleteCourse(id);
    }
    //getAllListOfCourse------------------------------------------
    private static void listCourses(){
        List<Course> courses=CourseCRUD.getAllCourses();
        if(courses!=null){
            courses.forEach(System.out::println);
        }
    }
}