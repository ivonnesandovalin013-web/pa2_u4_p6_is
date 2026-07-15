package uce.edu.ec.pa.domain.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "notificacion" )
public class Notificacion extends PanacheEntityBase {
    @Id
    @SequenceGenerator(name = "seq_notificacion_generator", sequenceName = "seq_notificacion", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_notificacion_generator")
    @Column(name = "noti_id")
    private Integer id;
    @Column(name = "noti_destinatario")
    private String destinatario;
    @Column(name = "noti_titulo")
    private String titulo;
    @Column(name = "noti_contenido")
    private String contenido;
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getDestinatario() {
        return destinatario;
    }
    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getContenido() {
        return contenido;
    }
    public void setContenido(String contenido) {
        this.contenido = contenido;
    }
    @Override
    public String toString() {
        return "Notificacion [id=" + id + ", destinatario=" + destinatario + ", titulo=" + titulo + ", contenido="
                + contenido + "]";
    }

    
    
    

}
