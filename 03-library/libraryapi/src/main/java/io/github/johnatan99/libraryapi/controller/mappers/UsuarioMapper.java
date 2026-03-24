package io.github.johnatan99.libraryapi.controller.mappers;

import io.github.johnatan99.libraryapi.controller.dto.UsuarioDTO;
import io.github.johnatan99.libraryapi.model.Usuario;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    Usuario toEntity(UsuarioDTO dto);
}
