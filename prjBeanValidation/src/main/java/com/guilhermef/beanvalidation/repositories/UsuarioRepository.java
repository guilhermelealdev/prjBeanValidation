package com.guilhermef.beanvalidation.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.guilhermef.beanvalidation.entities.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>{

}
