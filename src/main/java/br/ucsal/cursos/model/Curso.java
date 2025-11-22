package br.ucsal.cursos.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String areaDeConhecimento;
    private String modalidade;
    private String nivelDeEnsino;
    private String habilitacao;
    private String turno;
    private int semestres;
    private String cargaHoraria;
}
