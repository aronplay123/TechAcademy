package com.techacademy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.techacademy.entity.Certificado;
import com.techacademy.repository.CertificadoRepository;

@Service
public class CertificadoService {

    @Autowired
    private CertificadoRepository certificadoRepository;

    public List<Certificado> listar() {
        return certificadoRepository.findAll();
    }

    public Certificado guardar(Certificado certificado) {
        return certificadoRepository.save(certificado);
    }

    public Certificado buscar(Long id) {
        return certificadoRepository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        certificadoRepository.deleteById(id);
    }

}