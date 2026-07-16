package uce.edu.ec.pa.web.resource;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import uce.edu.ec.pa.application.service.ReporteService;
import uce.edu.ec.pa.domain.model.Reporte;
//Como es una app web necesito una ruta que acceda a reporte y para eso uso la anotacion @Path
@Path("/reportes")
public class ReporteResource {

    @Inject
    private ReporteService reporteService;

    //http://localhost:8080/reportes/porId/1
    @Path("/porId/{id1}") //para llegar al metodo
    @GET
    public Reporte buscarPorId(@PathParam("id1") Integer id){
        return this.reporteService.buscarPorId(id);
    }

    @Path("/todos")
    @GET
    public List<Reporte> buscarTodos(){
        return this.reporteService.buscarTodos();
    }

    //Cuando creo el verbo que debemos usar es el verbo post
    @Path("/guardar")
    @POST
    public void guardar(Reporte reporte){
        this.reporteService.guardar(reporte);
    }

    @Path("/actualizar/{id}") //une el concepto del Reporte y @PathParam
    @PUT //para actulizar usamos el verbo put
    public void actualizar(Reporte reporte, @PathParam("id") Integer id){ //recibo el reporte y el id de actualizar
        this.reporteService.actualizar(reporte, id);
    }

    @Path("/eliminar/{id}")
    @DELETE //verbo para elimar es DELETE
    public void eliminar(@PathParam("id") Integer id){
        this.reporteService.eliminar(id);
    }

}
