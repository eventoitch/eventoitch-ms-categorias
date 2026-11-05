package itch.tpw.repository;


import java.util.List;
import java.util.Optional;
import itch.tpw.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    List<Categoria> findByEstatusOrderByNombreAsc(Integer estatus);

    Optional<Categoria> findByIdAndEstatus(Long id, Integer estatus);

    Optional<Categoria> findByNombreIgnoreCase(String nombre);

}
