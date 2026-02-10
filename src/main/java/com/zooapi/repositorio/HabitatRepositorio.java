package com.zooapi.repositorio;

import com.zooapi.model.Habitat;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Capa donde se guardan los datos
 * o en sus defecto mandarlos a la base de datos
 * **/

@Service //Si estuviera en una base de datos seria repository
public class HabitatRepositorio {

    private int habitatId = 1; // Como no hay base de datos nosotros creamos un ID autoincremental
    List<Habitat> habitats = new ArrayList<>();

    public HabitatRepositorio(){

    }
    public Habitat guardarHabitad(Habitat habitat) {
        habitats.add(habitat);
        habitat.setHabitatId(habitatId);
        habitatId++;
        return habitat;
    }
}
