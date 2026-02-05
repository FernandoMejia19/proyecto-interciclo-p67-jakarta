package bussines;


import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import model.Notificacion;
import service.EmailService;

@Stateless
public class NotificacionGestion {
    // Comenta esto para que no intente inicializar el DAO
    // private NotificacionDAO dao = new NotificacionDAO();

    @Inject
    private EmailService emailService;

    public void procesarNotificacion(Notificacion n) {
        // 1. Lógica de negocio: COMENTADO para evitar error de BD
        // dao.guardar(n);
        
        // 2. Lógica de negocio: Solo disparamos el envío
        emailService.enviar(n.getEmailDestinatario(), n.getDescripcion());
    }
}