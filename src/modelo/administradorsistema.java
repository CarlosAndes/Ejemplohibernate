package modelo;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Column;

@Entity
@Table(name = "administradorsistema")
public class administradorsistema {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idadmin")
    private int idadmin;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "identificacion")
    private String identificacion;

    @Column(name = "correo")
    private String correo;

    @Column(name = "contrasena")
    private String contrasena;

    @Column(name = "id_rol")
    private int idRol;

    @Column(name = "usuario")
    private String usuario;

    // Constructor vacío
    public administradorsistema() { }

    // Constructor sin idadmin porque se genera automáticamente
    public administradorsistema(String nombre, String identificacion, String correo, String contrasena, int idRol, String usuario) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.correo = correo;
        this.contrasena = contrasena;
        this.idRol = idRol;
        this.usuario = usuario;
    }

    // Getters y Setters
    public int getIdadmin() { return idadmin; }
    public void setIdadmin(int idadmin) { this.idadmin = idadmin; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public int getIdRol() { return idRol; }
    public void setIdRol(int idRol) { this.idRol = idRol; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    @Override
    public String toString() {
        return "administradorsistema [idadmin=" + idadmin +
                ", nombre=" + nombre +
                ", identificacion=" + identificacion +
                ", correo=" + correo +
                ", contrasena=" + contrasena +
                ", idRol=" + idRol +
                ", usuario=" + usuario + "]";
    }
}

