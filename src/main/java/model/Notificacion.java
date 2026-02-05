package model;

import java.io.Serializable;

// Hemos quitado @Entity y @Table para evitar que WildFly busque una base de datos
public class Notificacion implements Serializable {
    private static final long serialVersionUID = 1L;

    // Quitamos @Id y @GeneratedValue
    private Integer id;
    private String emailDestinatario;
    private String descripcion;

    // Constructor vacío obligatorio para que JAX-RS (JSON) funcione
    public Notificacion() {
    }

    public Notificacion(String emailDestinatario, String descripcion) {
        this.emailDestinatario = emailDestinatario;
        this.descripcion = descripcion;
    }

    // Getters y Setters normales
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmailDestinatario() {
        return emailDestinatario;
    }

    public void setEmailDestinatario(String emailDestinatario) {
        this.emailDestinatario = emailDestinatario;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}