package com.EcommerceBikeMain.Persintense.Entidades;

import java.util.HashSet;
import java.util.Set;

import com.EcommerceBikeMain.Persintense.Entidades.Base.Base;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "usuarios")
public class Usuario extends Base {
  @Column(name = "UserName", unique = true, nullable = false, length = 50)
  private String UserName;

  @Column(nullable = false, unique = true, length = 150)
  private String email;

  @Column(nullable = false, length = 200)
  private String passwordHash;

  @ManyToMany(fetch = FetchType.EAGER)
  @JoinTable(name = "usuario_roles", joinColumns = @JoinColumn(name = "usuario_id"), inverseJoinColumns = @JoinColumn(name = "rol_id"))
  private Set<Rol> roles = new HashSet<>();

  @Column(name = "Activo", nullable = false)
  private boolean Activo;

  @Column(name = "FechaExpiracion", nullable = true)
  private String FechaExpiracion;
}
