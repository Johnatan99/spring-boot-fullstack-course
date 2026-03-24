package io.github.johnatan99.libraryapi.controller.dto;

import io.github.johnatan99.libraryapi.model.GeneroLivro;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import org.hibernate.validator.constraints.ISBN;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Schema(name = "Livro")
public record CadastroLivroDTO(
        @ISBN
        @NotBlank(message = "Campo ISBN é obrigatório.")
        @Schema(name = "isbn")
        String isbn,

        @NotBlank(message = "Campo título é obrigatório.")
        @Schema(name = "titulo")
        String titulo,

        @NotNull(message = "Campo data de publicação é obrigatório")
        @Past(message = "Não pode ser uma data futura.")
        @Schema(name = "dataPublicacao")
        LocalDate dataPublicacao,

        @Schema(name = "genero")
        GeneroLivro genero,

        @Schema(name = "preco")
        BigDecimal preco,

        @NotNull(message = "Campo id autor é obrigatório")
        @Schema(name = "idAutor")
        UUID idAutor
) {

}
