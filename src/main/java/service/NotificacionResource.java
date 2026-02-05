package service;


import bussines.NotificacionGestion;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import model.Notificacion;

@Path("/notificaciones")
@Produces("application/json")
@Consumes("application/json")
public class NotificacionResource {

    @Inject
    private NotificacionGestion gestion;

    @POST
    public Response crear(Notificacion n) {
        gestion.procesarNotificacion(n);
        return Response.status(201).entity("Notificación procesada").build();
    }
    @GET
    public String test() {
        return "API funcionando";
    }
}