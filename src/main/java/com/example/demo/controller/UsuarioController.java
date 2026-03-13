package com.example.demo.controller;

import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.UsuarioService;
import com.example.demo.model.Usuario;
import java.util.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

	//private final UsuarioRepository usuarioRepository;
	private  UsuarioService usuarioService;
	
	public UsuarioController (UsuarioService usuarioService) {
		this.usuarioService = usuarioService;
	}
	
	@GetMapping
	public List<Usuario> listar(){
		
		return this.usuarioService.obtenerUsuarios();
	}
	@PostMapping
	public Usuario crear(@RequestBody Usuario usuario) {
		return this.usuarioService.guardar(usuario);
	}
	
	
	@GetMapping("/{id}")
	public Usuario obtener(@PathVariable Long id) {
		
		return this.usuarioService.obtenerPorId(id);
	}
	
	@PutMapping("/{id}")
	public Usuario actualizar(@PathVariable Long id,@RequestBody Usuario usuario) {
		usuario.setId(id);
		return this.usuarioService.guardar(usuario);
	}
	
	@DeleteMapping("/id")
	public void eliminar(@PathVariable Long id) {
		this.usuarioService.eliminar(id);
	}
}
