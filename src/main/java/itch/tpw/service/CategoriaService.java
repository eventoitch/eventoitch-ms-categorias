package itch.tpw.service;

import java.util.List;

import itch.tpw.dto.CategoriaDto;

public interface CategoriaService {

	//crear categoría (o reactivarla si estaba eliminada)
	CategoriaDto createCategoria(CategoriaDto categoriaDto);

	//buscar categoría por ID
	CategoriaDto getCategoriaById(Long id);

	//mostrar toda la lista (solo activas)
	List<CategoriaDto> getAllCategorias();

	//método de modificar un registro
	CategoriaDto updateCategoria(Long categoriaId, CategoriaDto categoriaDto);

	//método para eliminar una categoría (borrado lógico, estatus = 0)
	void deleteCategoria(Long categoriaId);
	
	//buscar categoría por nombre
	CategoriaDto getCategoriaByNombre(String nombre);
	
	//mostrar lista de categorias inactivas 
	//listar las categorias eliminadas (estatus 0)
	List<CategoriaDto> getCategoriasEliminadas();

}