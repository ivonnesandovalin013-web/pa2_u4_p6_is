package uce.edu.ec.pa.infrastructure.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.domain.model.Notificacion;
@Transactional
@ApplicationScoped
public class NotificacionRepositoryImpl implements PanacheRepositoryBase<Notificacion, Integer>{

}
