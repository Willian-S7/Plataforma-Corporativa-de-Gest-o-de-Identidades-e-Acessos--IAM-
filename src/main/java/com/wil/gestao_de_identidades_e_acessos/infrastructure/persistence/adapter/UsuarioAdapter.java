package com.wil.gestao_de_identidades_e_acessos.infrastructure.persistence.adapter;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.wil.gestao_de_identidades_e_acessos.application.port.UsuarioRepository;
import com.wil.gestao_de_identidades_e_acessos.domain.model.Usuario;
import com.wil.gestao_de_identidades_e_acessos.infrastructure.persistence.entity.UsuarioEntity;
import com.wil.gestao_de_identidades_e_acessos.infrastructure.persistence.mapper.UsuarioMapper;
import com.wil.gestao_de_identidades_e_acessos.infrastructure.persistence.repository.UsuarioJpaRepository;

@Repository
public class UsuarioAdapter implements UsuarioRepository {

    private UsuarioJpaRepository jpaRepository;
    private UsuarioMapper mapper;

    public UsuarioAdapter(UsuarioJpaRepository jpaRepository, UsuarioMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Usuario save(Usuario usuario) {

        UsuarioEntity entity = mapper.toEntity(usuario);

        UsuarioEntity salvo = jpaRepository.save(entity);

        return mapper.toDomain(salvo);
    }

    @Override
    public Optional<Usuario> findById(Long id) {
        return jpaRepository.findById(id).map(usuario -> mapper.toDomain(usuario));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Usuario> findByEmailIgnoreCase(String email) {
        return jpaRepository.findByEmailIgnoreCase(email).map(usuario -> mapper.toDomain(usuario));
    }

    @Override
    public List<Usuario> findAll() {
        return jpaRepository.findAll().stream().map(usuario -> mapper.toDomain(usuario)).toList();
    }

    @Override
    public boolean existsByEmailIgnoreCase(String email) {
        return jpaRepository.existsByEmailIgnoreCase(email);
    }

    @Override
    public boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id) {
        return jpaRepository.existsByEmailIgnoreCaseAndIdNot(email, id);
    }

    @Override
    public Optional<Usuario> findByIdForUpdate(Long id){
        return jpaRepository.findByIdForUpdate(id).map(usuario -> mapper.toDomain(usuario));
    }
}
