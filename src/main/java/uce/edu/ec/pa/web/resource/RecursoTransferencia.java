package uce.edu.ec.pa.web.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import uce.edu.ec.pa.application.service.TransferenciaService;

@Path("/transferencia")
public class RecursoTransferencia {

    @Inject
    private TransferenciaService service;

    @Path("/realizar")
    @POST
    public String realizarTransferencia(TransferenciaResource transferencia){//No necesariamente debe estar una entidad, puedo poner cualquier objeto 
    // que sea un recurso conocida como fachada
        return this.service.realizarTransferencia(transferencia.getCuentaOrigen(), 
        transferencia.getCuentaDestino(), transferencia.getMonto());
    }

    @Path("/realizarReactiva")
    @POST
    public String realizarTransferenciaReactiva(TransferenciaResource transferencia){//No necesariamente debe estar una entidad, puedo poner cualquier objeto 
    // que sea un recurso conocida como fachada
        return this.service.realizarTransferenciaReactiva(transferencia.getCuentaOrigen(), 
        transferencia.getCuentaDestino(), transferencia.getMonto());
    }

}
