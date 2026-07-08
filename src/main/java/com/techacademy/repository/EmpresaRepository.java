package com.techacademy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.techacademy.entity.Empresa;

public interface EmpresaRepository extends JpaRepository<Empresa, Integer> {
}