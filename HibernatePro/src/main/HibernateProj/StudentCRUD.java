package narsing.patil.Stud;
//StudentCRUD.java – CRUD operations for Student------------------------------------------------------------------------
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class StudentCRUD {

    //function to add the student--------------------------
    public static void addStudent(Student student) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(student);
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.getStatus().canRollback()) {
                tx.rollback();
            }
            e.printStackTrace();
        }
    }


    //function to update the student--------------------------
    public static void updateStudent(Student student){
     Transaction txn=null;
     try(Session session=HibernateUtil.getSessionFactory().openSession()){
         txn=session.beginTransaction();
         session.merge(student);
         txn.commit();
         System.out.println("Student updated using the merge:"+student);
     } catch (Exception e) {
         if(txn!=null){
             txn.rollback();
         }
         e.printStackTrace();
       }
    }

    //delete student according to the id
    public static void deleteStudent(Long studId){
        Transaction txn=null;
        try(Session session=HibernateUtil.getSessionFactory().openSession()){
            Student student=session.get(Student.class,studId);
            if(student!=null){
                session.remove(student);
                System.out.println("Deleted student:"+student);
            }else{
                System.out.println("Student not fount with ID"+studId);
            }
            txn.commit();
        } catch (Exception e) {
            if(txn!=null){
                txn.rollback();
                e.printStackTrace();
            }
        }
    }

    //get the student data according to the id
    public static Student getStudent(Long studId){
        try(Session session=HibernateUtil.getSessionFactory().openSession()){
            return session.get(Student.class,studId);
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
    //get all student that are in the list using the Query i.e custom HOl query
    public  static List<Student> getAllStudents(){
        try(Session session=HibernateUtil.getSessionFactory().openSession()){
            return session.createQuery("from Student", Student.class).list();
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
}
