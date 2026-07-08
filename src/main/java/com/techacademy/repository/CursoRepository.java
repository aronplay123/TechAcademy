package com.techacademy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.techacademy.entity.Curso;

public interface CursoRepository extends JpaRepository<Curso, Integer> {
}