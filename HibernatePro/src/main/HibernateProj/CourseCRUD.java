package narsing.patil.Stud;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

//CourseCRUD.java – CRUD operations for Course---------------------------------------------------------
public class CourseCRUD {

    //add course data to the database---------------------------------
    public static void addCourse(Course course) {
        Transaction txn = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            txn = session.beginTransaction();
            session.persist(course);
            txn.commit();
            System.out.println("course added:" + course);
        } catch (Exception e) {
            if (txn != null) {
                txn.rollback();
            }
            e.printStackTrace();
        }
    }


    //update course in the database--------------------------------------
    public static void updateCourse(Course course) {
        Transaction txn = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            txn = session.beginTransaction();
            session.merge(course);
            txn.commit();
            System.out.println("Course updated:" + course);
        } catch (Exception e) {
            if (txn != null) {
                txn.rollback();
            }
            e.printStackTrace();
        }
    }

//delete Course table data by courseId----------------------------------------------------------------------
    public static void deleteCourse(Long courseId) {
        Transaction txn = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            txn = session.beginTransaction();
            Course course = session.get(Course.class, courseId);
                if (course != null) {
                    session.remove(course);
                    System.out.println("Deleted Course:" + course);
                } else {
                    System.out.println("Course not found with ID:" + courseId);
                }
                txn.commit();
            } catch(Exception e){
                if (txn != null) {
                    txn.rollback();
                }
                e.printStackTrace();
            }
        }


        //get course class data by the id----------------------------------------
    public static Course getCourse(Long courseId) {
        try(Session session=HibernateUtil.getSessionFactory().openSession()){
            return session.get(Course.class,courseId);
        } catch (Exception e) {
            e.printStackTrace();
            return  null;
        }
    }


       //getAllCourse data from the given collection of the class
    public static List<Course> getAllCourses(){
        try(Session session=HibernateUtil.getSessionFactory().openSession()){
            return  session.createQuery("from Course",Course.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


}








