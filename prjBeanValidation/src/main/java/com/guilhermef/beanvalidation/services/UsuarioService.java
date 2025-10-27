package com.guilhermef.beanvalidation.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.guilhermef.beanvalidation.entities.Usuario;
import com.guilhermef.beanvalidation.repositories.UsuarioRepository;

@Service
public class UsuarioService {
	
	private final UsuarioRepository usuarioRepository;
	
	public UsuarioService(UsuarioRepository usuarioRepository) {
		this.usuarioRepository = usuarioRepository;
	}
	
	public Usuario saveUsuario(Usuario usuario) {
		return usuarioRepository.save(usuario);
	}

	public Usuario getUsuarioById(Long id) {
		return usuarioRepository.findById(id).orElse(null);
	}
	public List<Usuario> getAllUsuarios(){
		return usuarioRepository.findAll();
	}
	
}
