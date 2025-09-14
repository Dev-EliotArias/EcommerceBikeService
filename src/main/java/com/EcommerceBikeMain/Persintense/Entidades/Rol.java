package com.EcommerceBikeMain.Persintense.Entidades;

import com.EcommerceBikeMain.Persintense.Entidades.Base.Base;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "roles")
public class Rol extends Base {
  @Column(nullable = false, unique = true, length = 50)
  private String nombre; // "ADMIN", "VENDEDOR"
}
