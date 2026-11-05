package itch.tpw.mapper;

import itch.tpw.dto.CategoriaDto;
import itch.tpw.entity.Categoria;

public class CategoriaMapper {

	public static CategoriaDto maptoCategoriaDto(Categoria categoria) {
		CategoriaDto dto = new CategoriaDto();

		dto.setId(categoria.getId());
		dto.setNombre(categoria.getNombre());
		dto.setDescripcion(categoria.getDescripcion());
		dto.setColorIdentificador(categoria.getColorIdentificador());
		dto.setEstatus(categoria.getEstatus());

		return dto;
	}

	public static Categoria maptoCategoria(CategoriaDto categoriaDto) {
		Categoria categoria = new Categoria();

		categoria.setId(categoriaDto.getId());
		categoria.setNombre(categoriaDto.getNombre());
		categoria.setDescripcion(categoriaDto.getDescripcion());
		categoria.setColorIdentificador(categoriaDto.getColorIdentificador());
		categoria.setEstatus(categoriaDto.getEstatus());

		return categoria;
	}
}