package com.itm.calendario.core.servicios;

import java.util.List;

import com.itm.calendario.dominio.dtos.CalendarioDiaDto;
import com.itm.calendario.dominio.dtos.FestivoDto;

public interface ICalendarioServicio {

    List<FestivoDto> obtenerFestivos(int anio);

    boolean generarCalendario(int anio);

    List<CalendarioDiaDto> listarCalendario(int anio);
}
