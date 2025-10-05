package Conexion;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.List;
import modelo.administradorsistema;

public class PruebaHibernate {

    public static void main(String[] args) {
        SessionFactory factory = null;
        Session session = null;

        try {
            factory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .addAnnotatedClass(administradorsistema.class)
                    .buildSessionFactory();

            session = factory.openSession();
            session.beginTransaction();

            // Consulta todos los registros
            List<administradorsistema> lista = session
                    .createQuery("from administradorsistema", administradorsistema.class)
                    .list();

            System.out.println("=== Lista de administradorsistema ===");
            for (administradorsistema a : lista) {
                System.out.println(a);
            }

            session.getTransaction().commit();
            System.out.println("✅ Datos obtenidos correctamente.");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (session != null && session.isOpen()) session.close();
            if (factory != null) factory.close();
        }
    }
}

