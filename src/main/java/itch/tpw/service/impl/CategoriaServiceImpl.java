package itch.tpw.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import itch.tpw.dto.CategoriaDto;
import itch.tpw.entity.Categoria;
import itch.tpw.mapper.CategoriaMapper;
import itch.tpw.repository.CategoriaRepository;
import itch.tpw.service.CategoriaService;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CategoriaServiceImpl implements CategoriaService {

	private CategoriaRepository categoriaRepository;

	@Override
	public CategoriaDto createCategoria(CategoriaDto categoriaDto) {
		String nombre = categoriaDto.getNombre().trim();
		Optional<Categoria> existente = categoriaRepository.findByNombreIgnoreCase(nombre);

		if (existente.isPresent()) {
			Categoria categoria = existente.get();

			//existe y está activa no se repite
			if (categoria.getEstatus() == 1) {
				throw new ResponseStatusException(HttpStatus.CONFLICT,
						"Ya existe una categoría con el nombre: " + nombre);
			}

			// existe pero tiene status 0 se reactiva
			categoria.setDescripcion(categoriaDto.getDescripcion());
			categoria.setColorIdentificador(categoriaDto.getColorIdentificador());
			categoria.setEstatus(1);
			Categoria reactivada = categoriaRepository.save(categoria);
			return CategoriaMapper.maptoCategoriaDto(reactivada);
		}

		// crear nueva
		Categoria categoria = CategoriaMapper.maptoCategoria(categoriaDto);
		categoria.setId(null);
		categoria.setNombre(nombre);
		categoria.setEstatus(1);
		Categoria savedCategoria = categoriaRepository.save(categoria);
		return CategoriaMapper.maptoCategoriaDto(savedCategoria);
	}

	@Override
	public CategoriaDto getCategoriaById(Long categoriaId) {
		Categoria categoria = categoriaRepository.findByIdAndEstatus(categoriaId, 1).orElseThrow(
				() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
						"La categoría no existe con el ID: " + categoriaId));
		return CategoriaMapper.maptoCategoriaDto(categoria);
	}

	@Override
	public List<CategoriaDto> getAllCategorias() {
		List<Categoria> categorias = categoriaRepository.findByEstatusOrderByNombreAsc(1);
		return categorias.stream().map(categoria -> CategoriaMapper.maptoCategoriaDto(categoria))
				.collect(Collectors.toList());
	}

	@Override
	public CategoriaDto updateCategoria(Long categoriaId, CategoriaDto categoriaDto) {
		Categoria categoria = categoriaRepository.findByIdAndEstatus(categoriaId, 1).orElseThrow(
				() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
						"La categoría no existe con el ID: " + categoriaId));

		String nombre = categoriaDto.getNombre().trim();

		//no repetir categorias con mismo nombre 
		Optional<Categoria> otra = categoriaRepository.findByNombreIgnoreCase(nombre);
		if (otra.isPresent() && !otra.get().getId().equals(categoriaId)) {
			throw new ResponseStatusException(HttpStatus.CONFLICT,
					"Ya existe otra categoría con el nombre: " + nombre);
		}

		categoria.setNombre(nombre);
		categoria.setDescripcion(categoriaDto.getDescripcion());
		categoria.setColorIdentificador(categoriaDto.getColorIdentificador());
		Categoria updatedCategoria = categoriaRepository.save(categoria);
		return CategoriaMapper.maptoCategoriaDto(updatedCategoria);
	}

	@Override
	public void deleteCategoria(Long categoriaId) {
		Categoria categoria = categoriaRepository.findByIdAndEstatus(categoriaId, 1).orElseThrow(
				() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
						"La categoría no existe con el ID: " + categoriaId));

		// borrado lógico solo se cambia el estatus a 0
		categoria.setEstatus(0);
		categoriaRepository.save(categoria);
	}

	@Override
	public CategoriaDto getCategoriaByNombre(String nombre) {
		Categoria categoria = categoriaRepository.findByNombreIgnoreCase(nombre.trim())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
						"La categoría no existe con el nombre: " + nombre));
		if (categoria.getEstatus() == 0) {
		    throw new ResponseStatusException(HttpStatus.NOT_FOUND,
		            "La categoría no existe con el nombre: " + nombre);
		}
		return CategoriaMapper.maptoCategoriaDto(categoria);
	}
	
	@Override
	public List<CategoriaDto> getCategoriasEliminadas() {
	    List<Categoria> categorias = categoriaRepository.findByEstatusOrderByNombreAsc(0);
	    return categorias.stream()
	            .map(CategoriaMapper::maptoCategoriaDto)
	            .collect(Collectors.toList());
	}
}