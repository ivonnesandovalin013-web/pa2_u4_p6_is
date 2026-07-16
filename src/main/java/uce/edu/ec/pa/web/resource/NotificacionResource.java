package uce.edu.ec.pa.web.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.Path;
import uce.edu.ec.pa.application.service.NotificacionService;
import uce.edu.ec.pa.domain.model.Notificacion;


@Path("/notificacion")
public class NotificacionResource {

    @Inject
    private NotificacionService notificacionService;

    public Notificacion buscarPorId(Integer id){
        return this.notificacionService.buscarPorId(id);
    }

}
