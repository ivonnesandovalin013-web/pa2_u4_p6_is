package uce.edu.ec.pa.application.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.domain.model.Notificacion;
import uce.edu.ec.pa.domain.model.Reporte;
import uce.edu.ec.pa.infrastructure.repository.NotificacionRepositoryImpl;
@Transactional
@ApplicationScoped
public class NotificacionService {

    @Inject
    private NotificacionRepositoryImpl notificacionRepositoryImpl;

    public void guardar(Notificacion notificacion){
        this.notificacionRepositoryImpl.persist(notificacion);
    }

    public List<Notificacion> buscarTodos(){
        return (List<Notificacion>) this.notificacionRepositoryImpl.findAll();
    }

    public Notificacion buscarPorId(Integer id){
        return this.notificacionRepositoryImpl.findById(id);
    }

    public void actualizar(Notificacion notificacionActualizado, Integer id){
        Notificacion notificacionBase = this.buscarPorId(id);

        notificacionBase.setTitulo(notificacionActualizado.getTitulo());
        notificacionBase.setDestinatario(notificacionActualizado.getDestinatario());
        notificacionBase.setContenido(notificacionActualizado.getContenido());

    }

    public void actualizar2(Notificacion notificacion, Integer id){

        Notificacion notificacionBase  = this.buscarPorId(notificacion.getId());
    }

    public void eliminar(Integer id){
        this.notificacionRepositoryImpl.deleteById(id);
    }

}
