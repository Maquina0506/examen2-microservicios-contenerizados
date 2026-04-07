package com.itm.calendario.aplicacion.servicios;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.itm.calendario.core.servicios.ICalendarioServicio;
import com.itm.calendario.dominio.dtos.CalendarioDiaDto;
import com.itm.calendario.dominio.dtos.FestivoDto;
import com.itm.calendario.dominio.entidades.CalendarioDia;
import com.itm.calendario.dominio.entidades.Tipo;
import com.itm.calendario.infraestructura.repositorios.ICalendarioRepositorio;
import com.itm.calendario.infraestructura.repositorios.ITipoRepositorio;

import jakarta.annotation.PostConstruct;

@Service
public class CalendarioServicio implements ICalendarioServicio {

    private static final String DIA_LABORAL = "Día laboral";
    private static final String FIN_DE_SEMANA = "Fin de semana";
    private static final String DIA_FESTIVO = "Día festivo";

    private final ICalendarioRepositorio calendarioRepositorio;
    private final ITipoRepositorio tipoRepositorio;
    private final RestTemplate restTemplate;

    @Value("${festivos.api.base-url:http://localhost:8080/api/festivos}")
    private String festivosApiBaseUrl;

    public CalendarioServicio(ICalendarioRepositorio calendarioRepositorio,
                              ITipoRepositorio tipoRepositorio) {
        this.calendarioRepositorio = calendarioRepositorio;
        this.tipoRepositorio = tipoRepositorio;
        this.restTemplate = new RestTemplate();
    }

    @PostConstruct
    public void inicializarTipos() {
        crearTipoSiNoExiste(DIA_LABORAL);
        crearTipoSiNoExiste(FIN_DE_SEMANA);
        crearTipoSiNoExiste(DIA_FESTIVO);
    }

    private void crearTipoSiNoExiste(String nombre) {
        tipoRepositorio.findByNombre(nombre).orElseGet(() -> tipoRepositorio.save(new Tipo(nombre)));
    }

    @Override
    public List<FestivoDto> obtenerFestivos(int anio) {
        String url = festivosApiBaseUrl + "/obtener/" + anio;
        try {
            ResponseEntity<List<FestivoDto>> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<List<FestivoDto>>() {
                    });
            return response.getBody() == null ? List.of() : response.getBody();
        } catch (RestClientException ex) {
            throw new IllegalStateException("No fue posible consultar la API de festivos: " + ex.getMessage(), ex);
        }
    }

    @Override
    @Transactional
    public boolean generarCalendario(int anio) {
        LocalDate fechaInicial = LocalDate.of(anio, 1, 1);
        LocalDate fechaFinal = LocalDate.of(anio, 12, 31);
        calendarioRepositorio.deleteByFechaBetween(fechaInicial, fechaFinal);

        Set<LocalDate> fechasFestivas = new HashSet<>();
        for (FestivoDto festivo : obtenerFestivos(anio)) {
            if (festivo.getFecha() != null) {
                fechasFestivas.add(festivo.getFecha());
            }
        }

        Tipo tipoLaboral = obtenerTipo(DIA_LABORAL);
        Tipo tipoFinSemana = obtenerTipo(FIN_DE_SEMANA);
        Tipo tipoFestivo = obtenerTipo(DIA_FESTIVO);

        Locale locale = new Locale("es", "ES");
        for (LocalDate fecha = fechaInicial; !fecha.isAfter(fechaFinal); fecha = fecha.plusDays(1)) {
            CalendarioDia dia = new CalendarioDia();
            dia.setFecha(fecha);
            dia.setDescripcion(capitalizar(fecha.getDayOfWeek().getDisplayName(TextStyle.FULL, locale)));

            if (fechasFestivas.contains(fecha)) {
                dia.setTipo(tipoFestivo);
            } else if (fecha.getDayOfWeek() == DayOfWeek.SATURDAY || fecha.getDayOfWeek() == DayOfWeek.SUNDAY) {
                dia.setTipo(tipoFinSemana);
            } else {
                dia.setTipo(tipoLaboral);
            }
            calendarioRepositorio.save(dia);
        }

        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CalendarioDiaDto> listarCalendario(int anio) {
        LocalDate fechaInicial = LocalDate.of(anio, 1, 1);
        LocalDate fechaFinal = LocalDate.of(anio, 12, 31);
        return calendarioRepositorio.findByFechaBetweenOrderByFechaAsc(fechaInicial, fechaFinal)
                .stream()
                .map(dia -> new CalendarioDiaDto(
                        dia.getId(),
                        dia.getFecha(),
                        dia.getTipo().getId(),
                        dia.getTipo().getNombre(),
                        dia.getDescripcion()))
                .toList();
    }

    private Tipo obtenerTipo(String nombre) {
        return tipoRepositorio.findByNombre(nombre)
                .orElseThrow(() -> new IllegalStateException("No existe el tipo configurado: " + nombre));
    }

    private String capitalizar(String valor) {
        if (valor == null || valor.isBlank()) {
            return valor;
        }
        return valor.substring(0, 1).toUpperCase() + valor.substring(1);
    }
}
