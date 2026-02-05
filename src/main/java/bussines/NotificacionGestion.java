package bussines;


import dao.NotificacionDAO;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import model.Notificacion;
import service.EmailService;

@Stateless
public class NotificacionGestion {
	private NotificacionDAO dao = new NotificacionDAO();


    @Inject
    private EmailService emailService;

    public void procesarNotificacion(Notificacion n) {
        // 1. Lógica de negocio: Guardar registro
        dao.guardar(n);
        
        // 2. Lógica de negocio: Disparar el envío
        emailService.enviar(n.getEmailDestinatario(), n.getDescripcion());
    }
}
