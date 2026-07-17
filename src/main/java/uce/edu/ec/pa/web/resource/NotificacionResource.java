package uce.edu.ec.pa.web.resource;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import uce.edu.ec.pa.application.service.NotificacionService;
import uce.edu.ec.pa.domain.model.Notificacion;


@Path("/notificacion")
public class NotificacionResource {

    @Inject
    private NotificacionService notificacionService;

    //http://localhost:8080/notificacion/porId/1
    @Path("/porId/{id1}")
    @GET
    public Notificacion buscarPorId(@PathParam("id1")Integer id){
        return this.notificacionService.buscarPorId(id);
    }

    @Path("/todos")
    @GET
    public List<Notificacion> buscarTodos(){
        return this.notificacionService.buscarTodos();
    }

    @Path("/guardar")
    @POST
    public void guardar(Notificacion notificacion){
        this.notificacionService.guardar(notificacion);
    }

    @Path("/actualizar/{id}")
    @PUT
    public void actualizar(Notificacion notificacion, @PathParam("id") Integer id){
        this.notificacionService.actualizar(notificacion, id);
    }

    @Path("/eliminar/{id}")
    @DELETE
    public void eliminar(@PathParam("id") Integer id){
        this.notificacionService.eliminar(id);
    }

    

    
    


}
