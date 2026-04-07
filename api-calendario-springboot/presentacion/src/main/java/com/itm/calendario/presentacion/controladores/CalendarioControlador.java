package com.itm.calendario.presentacion.controladores;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.itm.calendario.core.servicios.ICalendarioServicio;
import com.itm.calendario.dominio.dtos.CalendarioDiaDto;
import com.itm.calendario.dominio.dtos.FestivoDto;

@RestController
@RequestMapping("/api/calendario")
public class CalendarioControlador {

    private final ICalendarioServicio servicio;

    public CalendarioControlador(ICalendarioServicio servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/festivos/{anio}")
    public Map<String, Object> obtenerFestivos(@PathVariable int anio) {
        List<FestivoDto> festivos = servicio.obtenerFestivos(anio);
        Map<String, Object> respuesta = new LinkedHashMap<>();
        respuesta.put("anio", anio);
        respuesta.put("total", festivos.size());
        respuesta.put("festivos", festivos);
        return respuesta;
    }

    @PostMapping("/generar/{anio}")
    public Map<String, Object> generar(@PathVariable int anio) {
        boolean generado = servicio.generarCalendario(anio);
        return Map.of("anio", anio, "success", generado);
    }

    @GetMapping("/{anio}")
    public Map<String, Object> listar(@PathVariable int anio) {
        List<CalendarioDiaDto> calendario = servicio.listarCalendario(anio);
        return Map.of("anio", anio, "total", calendario.size(), "calendario", calendario);
    }

    @GetMapping("/listar/{anio}")
    public List<CalendarioDiaDto> listarPlano(@PathVariable int anio) {
        return servicio.listarCalendario(anio);
    }

    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of("ok", true, "service", "api-calendario-springboot");
    }
}
