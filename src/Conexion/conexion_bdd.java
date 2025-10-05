package Conexion;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import modelo.administradorsistema;
import java.util.List;
import java.util.Scanner;

public class conexion_bdd {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(administradorsistema.class)
                .buildSessionFactory();

        boolean salir = false;

        try {
            while (!salir) {
                System.out.println("\n=== MENÚ DE USUARIOS ===");
                System.out.println("1 - Agregar usuario");
                System.out.println("2 - Actualizar usuario");
                System.out.println("3 - Borrar usuario");
                System.out.println("4 - Listar usuarios");
                System.out.println("5 - Salir");
                System.out.print("Seleccione una opción: ");
                int opcion = sc.nextInt();
                sc.nextLine(); 

                switch (opcion) {
                    case 1:
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();
                        System.out.print("Identificación: ");
                        String identificacion = sc.nextLine();
                        System.out.print("Correo: ");
                        String correo = sc.nextLine();
                        System.out.print("Contraseña: ");
                        String contrasena = sc.nextLine();
                        System.out.print("ID Rol: ");
                        int idRol = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Usuario: ");
                        String usuario = sc.nextLine();

                        administradorsistema nuevo = new administradorsistema(
                                nombre, identificacion, correo, contrasena, idRol, usuario
                        );

                        executeTransaction(factory, session -> session.save(nuevo));
                        System.out.println("✅ Usuario agregado: " + usuario);
                        break;

                    case 2:
                        System.out.print("Usuario a actualizar: ");
                        String usuActualizar = sc.nextLine();

                        executeTransaction(factory, session -> {
                            administradorsistema uAct = session.createQuery(
                                    "from administradorsistema where usuario = :usuario", administradorsistema.class)
                                    .setParameter("usuario", usuActualizar)
                                    .uniqueResult();
                            if (uAct != null) {
                                System.out.print("Nuevo nombre: ");
                                uAct.setNombre(sc.nextLine());
                                System.out.print("Nueva identificación: ");
                                uAct.setIdentificacion(sc.nextLine());
                                System.out.print("Nuevo correo: ");
                                uAct.setCorreo(sc.nextLine());
                                System.out.print("Nueva contraseña: ");
                                uAct.setContrasena(sc.nextLine());
                                System.out.print("Nuevo ID Rol: ");
                                uAct.setIdRol(sc.nextInt());
                                sc.nextLine();
                                System.out.print("Nuevo usuario: ");
                                uAct.setUsuario(sc.nextLine());

                                session.update(uAct);
                                System.out.println("✅ Usuario actualizado: " + usuActualizar);
                            } else {
                                System.out.println("❌ Usuario no encontrado");
                            }
                        });
                        break;

                    case 3:
                        System.out.print("Usuario a borrar: ");
                        String usuBorrar = sc.nextLine();

                        executeTransaction(factory, session -> {
                            administradorsistema uBorrar = session.createQuery(
                                    "from administradorsistema where usuario = :usuario", administradorsistema.class)
                                    .setParameter("usuario", usuBorrar)
                                    .uniqueResult();
                            if (uBorrar != null) {
                                session.delete(uBorrar);
                                System.out.println("✅ Usuario borrado: " + usuBorrar);
                            } else {
                                System.out.println("❌ Usuario no encontrado");
                            }
                        });
                        break;

                    case 4:
                        executeTransaction(factory, session -> {
                            List<administradorsistema> lista = session.createQuery(
                                    "from administradorsistema", administradorsistema.class)
                                    .list();
                            System.out.println("\n=== Lista de usuarios ===");
                            lista.forEach(System.out::println);
                        });
                        break;

                    case 5:
                        salir = true;
                        break;

                    default:
                        System.out.println("❌ Opción no válida");
                }
            }
        } finally {
            factory.close();
            sc.close();
        }
    }

    // Función para manejar transacciones de forma segura
    private static void executeTransaction(SessionFactory factory, TransactionAction action) {
        Session session = null;
        try {
            session = factory.openSession();
            session.beginTransaction();
            action.execute(session);
            session.getTransaction().commit();
        } catch (Exception e) {
            if (session != null && session.getTransaction().isActive()) {
                session.getTransaction().rollback();
            }
            System.out.println("❌ Error en la transacción: " + e.getMessage());
        } finally {
            if (session != null) session.close();
        }
    }

    // Interfaz funcional para acciones de transacción
    @FunctionalInterface
    interface TransactionAction {
        void execute(Session session);
    }
}

