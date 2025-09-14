package com.EcommerceBikeMain.Persintense.Entidades.Base;

import java.time.Instant;
import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

/**
 * Entidad base para todos los objetos de la base de datos.
 * Con los datos de auditoria
 */
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
public class Base {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @Column(name = "Estado", nullable = false)
  private boolean estado;

  @CreatedBy
  @Column(name = "UsuarioCreacion", nullable = false)
  private String usuarioCreacion;

  @LastModifiedBy
  @Column(name = "UsuarioModificacion", nullable = false)
  private String usuarioModificacion;

  @CreatedDate
  @Column(name = "FechaCreacion", nullable = false, updatable = false)
  protected Instant fechaCreacion;

  @LastModifiedDate
  @Column(name = "FechaModificacion", nullable = false)
  protected Instant fechaModificacion;

}
