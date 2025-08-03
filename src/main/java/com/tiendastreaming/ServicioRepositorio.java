package com.tiendastreaming;

import com.tiendastreaming.modelo.Servicio;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ServicioRepositorio {
    private List<Servicio> servicios = new ArrayList<>();

    public void guardar(Servicio servicio) {
        servicios.add(servicio);
    }

    public List<Servicio> obtenerTodos() {
        return servicios;
    }
}