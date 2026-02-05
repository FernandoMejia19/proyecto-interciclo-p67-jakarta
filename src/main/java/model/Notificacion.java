package model;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "notificaciones")
public class Notificacion implements Serializable {
	private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "not_id")
    private Integer id;

    @Column(name = "not_email_destinatario")
    private String emailDestinatario;

    @Column(name = "not_descripcion")
    private String descripcion;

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

	public Notificacion( String emailDestinatario, String descripcion) {
		super();
		this.emailDestinatario = emailDestinatario;
		this.descripcion = descripcion;
	}
	public Notificacion() {
	}
    
}
