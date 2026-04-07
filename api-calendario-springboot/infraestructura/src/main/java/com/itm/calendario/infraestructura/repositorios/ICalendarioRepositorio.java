package com.itm.calendario.infraestructura.repositorios;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.itm.calendario.dominio.entidades.CalendarioDia;

@Repository
public interface ICalendarioRepositorio extends JpaRepository<CalendarioDia, Integer> {

    Optional<CalendarioDia> findByFecha(LocalDate fecha);

    List<CalendarioDia> findByFechaBetweenOrderByFechaAsc(LocalDate fechaInicial, LocalDate fechaFinal);

    @Transactional
    void deleteByFechaBetween(LocalDate fechaInicial, LocalDate fechaFinal);
}
