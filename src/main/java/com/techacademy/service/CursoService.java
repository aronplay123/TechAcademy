package com.techacademy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.techacademy.entity.Curso;
import com.techacademy.repository.CursoRepository;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    public List<Curso> listar() {
        return cursoRepository.findAll();
    }

    public Curso guardar(Curso curso) {
        return cursoRepository.save(curso);
    }

    public Curso buscar(Integer id) {
        return cursoRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        cursoRepository.deleteById(id);
    }

}