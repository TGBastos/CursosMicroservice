package br.ucsal.cursos.mapper;

import br.ucsal.cursos.dto.CursoDTO;
import br.ucsal.cursos.model.Curso;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CursoMapper {
    CursoDTO toDTO(Curso curso);
    Curso toEntity (CursoDTO cursoDTO);
}
