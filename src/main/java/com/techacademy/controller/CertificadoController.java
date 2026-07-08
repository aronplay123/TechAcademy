package com.techacademy.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.techacademy.entity.Certificado;
import com.techacademy.service.CertificadoService;

@RestController
@RequestMapping("/api/certificados")
@CrossOrigin(origins = "http://localhost:4200")
public class CertificadoController {

    @Autowired
    private CertificadoService certificadoService;

    @GetMapping
    public List<Certificado> listar() {
        return certificadoService.listar();
    }

    @GetMapping("/{id}")
    public Certificado buscar(@PathVariable Long id) {
        return certificadoService.buscar(id);
    }

    @PostMapping
    public Certificado guardar(@RequestBody Certificado certificado) {
        return certificadoService.guardar(certificado);
    }

    @PutMapping("/{id}")
    public Certificado actualizar(@PathVariable Long id, @RequestBody Certificado certificado) {

        certificado.setId(id);
        return certificadoService.guardar(certificado);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        certificadoService.eliminar(id);
    }

}