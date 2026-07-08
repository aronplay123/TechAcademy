package com.techacademy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.techacademy.entity.Certificado;

public interface CertificadoRepository extends JpaRepository<Certificado, Long> {
}