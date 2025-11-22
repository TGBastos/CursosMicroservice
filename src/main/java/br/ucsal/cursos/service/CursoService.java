package br.ucsal.cursos.service;

import br.ucsal.cursos.dto.CursoDTO;
import br.ucsal.cursos.mapper.CursoMapper;
import br.ucsal.cursos.model.Curso;
import br.ucsal.cursos.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;
    @Autowired
    private CursoMapper cursoMapper;

    public CursoDTO save(CursoDTO cursoDTO){
        Curso curso = cursoMapper.toEntity(cursoDTO);
        Curso cursoSalvo = cursoRepository.save(curso);
        return cursoMapper.toDTO(cursoSalvo);
    }

    public List<Curso> listar() {
        return cursoRepository.findAll();
    }

    public CursoDTO findById(Long id) {
        Curso documento = cursoRepository.findById(id).orElseThrow(() -> new RuntimeException("Documento não encontrado"));
        return cursoMapper.toDTO(documento);
    }

    public void delete (Long id) {
        cursoRepository.deleteById(id);
    }
}
