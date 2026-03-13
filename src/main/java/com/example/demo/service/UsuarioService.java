package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.repository.UsuarioRepository;
import com.example.demo.model.*;


@Service
public class UsuarioService {
	
	//private final UsuarioRepository usuarioRepository;
	@Autowired
	private  UsuarioRepository usuarioRepository;
	
	/*public UsuarioService(UsuarioRepository usuarioRepository) {
		this.usuarioRepository=this.usuarioRepository;
	}*/
	
	public List<Usuario> obtenerUsuarios(){
		return  this.usuarioRepository.findAll();
	}
	
	
	public Usuario guardar(Usuario usuario) {
		return this.usuarioRepository.save(usuario);
	}
	
	public Usuario obtenerPorId(Long id) {
		return this.usuarioRepository.getById(id);
	}
	
	public void eliminar(Long id) {
		this.usuarioRepository.deleteById(id);
	}
}
