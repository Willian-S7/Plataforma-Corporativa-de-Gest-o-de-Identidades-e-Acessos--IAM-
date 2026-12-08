package com.wil.gestao_de_identidades_e_acessos.infrastructure.persistence.mapper;

import org.springframework.stereotype.Component;

import com.wil.gestao_de_identidades_e_acessos.domain.model.Usuario;
import com.wil.gestao_de_identidades_e_acessos.infrastructure.persistence.entity.UsuarioEntity;

@Component 
public class UsuarioMapper {

    public UsuarioEntity toEntity (Usuario usuario) {
        
        UsuarioEntity entity = new UsuarioEntity();

        entity.setId(usuario.getId());
        entity.setNome(usuario.getNome());
        entity.setEmail(usuario.getEmail());
        entity.setSenhaHash(usuario.getSenhaHash());
        entity.setStatus(usuario.getStatus());
        entity.setTentativasFalhas(usuario.getTentativasFalhas());
        entity.setBloqueadoAte(usuario.getBloqueadoAte());
        entity.setDataCriacao(usuario.getDataCriacao());
        entity.setDataAtualizacao(usuario.getDataAtualizacao());
        entity.setDepartamentoId(usuario.getDepartamentoId());

        return entity;
    }

    public Usuario toDomain(UsuarioEntity entity){
        Usuario  usuario = new Usuario();

        usuario.setId(entity.getId());
        usuario.setNome(entity.getNome());
        usuario.setEmail(entity.getEmail());
        usuario.setSenhaHash(entity.getSenhaHash());
        usuario.setStatus(entity.getStatus());
        usuario.setTentativasFalhas(entity.getTentativasFalhas());
        usuario.setBloqueadoAte(entity.getBloqueadoAte());
        usuario.setDataCriacao(entity.getDataCriacao());
        usuario.setDataAtualizacao(entity.getDataAtualizacao());
        usuario.setDepartamentoId(entity.getDepartamentoId());

        return usuario;
    }
}
