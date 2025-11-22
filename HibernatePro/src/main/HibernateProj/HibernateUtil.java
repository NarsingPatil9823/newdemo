package narsing.patil.Stud;


import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

//Utility class for the sessionFactory
public class HibernateUtil {
    private static SessionFactory sessionFactory;
    static {
        try{
            Configuration cfg=new Configuration();

            //reads hibernate.cfg.xml file
            cfg.configure("hibernate.cfg.xml");

            sessionFactory=cfg.buildSessionFactory();
        }catch (Throwable ex){
            System.out.println("session factory creation failed:"+ex);
            throw  new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
    public static void shutdown(){
        getSessionFactory().close();
    }
}
