package com.EcommerceBikeMain.Repositories.Implementacion;

import org.springframework.stereotype.Repository;

import com.EcommerceBikeMain.Persintense.Entidades.Usuario;
import com.EcommerceBikeMain.Repositories.Implementacion.Base.BaseRepository;
import com.EcommerceBikeMain.Repositories.Interfaces.IUsuarioRepository;

@Repository
public class UsuarioRepository extends BaseRepository<Usuario, Integer> implements IUsuarioRepository{
    public UsuarioRepository() {
        super(Usuario.class);
    }

}
