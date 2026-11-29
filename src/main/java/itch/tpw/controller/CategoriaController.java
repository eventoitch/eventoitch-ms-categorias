package itch.tpw.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import itch.tpw.dto.CategoriaDto;
import itch.tpw.service.CategoriaService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

/*
 * Permisos (pizarrón): el ADMINISTRADOR administra las categorías.
 * Los GET de consulta son públicos (se configura en SecurityConfig); "eliminadas" solo admin.
 */
@CrossOrigin("*")

@RestController
@AllArgsConstructor
@RequestMapping("/api/categorias")

public class CategoriaController {

	private CategoriaService categoriaService;

	//construir agregar una categoría a REST API
	@PostMapping
	@PreAuthorize("hasRole('ADMINISTRADOR')")
	public ResponseEntity<CategoriaDto>
	createCategoria(@Valid @RequestBody CategoriaDto categoriaDto){
		CategoriaDto saveCategoria = categoriaService.createCategoria(categoriaDto);
		return new ResponseEntity<>(saveCategoria, HttpStatus.CREATED);
	}

	//construir get para el rest api de categoría (público)
	@GetMapping("{id}")
	public ResponseEntity<CategoriaDto> getCategoriaById(
			@PathVariable("id") Long categoriaId){
		CategoriaDto categoriaDto = categoriaService.getCategoriaById(categoriaId);
		return ResponseEntity.ok(categoriaDto);
	}

	//construir get para el rest api de todas las categorías (público)
	@GetMapping
	public ResponseEntity<List<CategoriaDto>> getAllCategorias(){
		List<CategoriaDto> categorias = categoriaService.getAllCategorias();
		return ResponseEntity.ok(categorias);
	}

	//construir put para el rest api de modificar una categoría
	@PutMapping("{id}")
	@PreAuthorize("hasRole('ADMINISTRADOR')")
	public ResponseEntity<CategoriaDto> updateCategoria(
			@PathVariable("id") Long id,
			@Valid @RequestBody CategoriaDto updateCategoriaDto){
		CategoriaDto categoriaDto = categoriaService.updateCategoria(id, updateCategoriaDto);
		return ResponseEntity.ok(categoriaDto);
	}

	//construir delete para el rest api de eliminar una categoría (borrado lógico)
	@DeleteMapping("{id}")
	@PreAuthorize("hasRole('ADMINISTRADOR')")
	public ResponseEntity<String> deleteCategoria(
			@PathVariable("id") Long categoriaId){
		categoriaService.deleteCategoria(categoriaId);
		return ResponseEntity.ok("Categoría eliminada correctamente con el ID: " + categoriaId);
	}
	
	//construir get para el rest api de categoría por nombre (público)
	@GetMapping("nombre/{nombre}")
	public ResponseEntity<CategoriaDto> getCategoriaByNombre(
			@PathVariable("nombre") String nombre){
		CategoriaDto categoriaDto = categoriaService.getCategoriaByNombre(nombre);
		return ResponseEntity.ok(categoriaDto);
	}
	
	//construir get para inactivas (solo admin)
	@GetMapping("eliminadas")
	@PreAuthorize("hasRole('ADMINISTRADOR')")
	public ResponseEntity<List<CategoriaDto>> getCategoriasEliminadas() {
	    List<CategoriaDto> categorias = categoriaService.getCategoriasEliminadas();
	    return ResponseEntity.ok(categorias);
	}
}
