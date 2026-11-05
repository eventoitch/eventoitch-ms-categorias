package itch.tpw.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class CategoriaDto {
	private Long id;

	@NotBlank(message = "El nombre es obligatorio")
	@Size(max = 80, message = "El nombre no debe exceder 80 caracteres")
	private String nombre;

	@Size(max = 255, message = "La descripción no debe exceder 255 caracteres")
	private String descripcion;

	@NotBlank(message = "El color identificador es obligatorio")
	@Pattern(regexp = "^#[0-9A-Fa-f]{6}$", message = "El color debe tener formato hexadecimal, p. ej. #1E88E5")
	private String colorIdentificador;

	private Integer estatus;
}