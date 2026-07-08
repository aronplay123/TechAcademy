package com.techacademy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.techacademy.entity.Empresa;
import com.techacademy.repository.EmpresaRepository;

@Service
public class EmpresaService {

    @Autowired
    private EmpresaRepository empresaRepository;

    public List<Empresa> listar() {
        return empresaRepository.findAll();
    }

    public Empresa guardar(Empresa empresa) {
        return empresaRepository.save(empresa);
    }

    public Empresa buscar(Integer id) {
        return empresaRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        empresaRepository.deleteById(id);
    }

}