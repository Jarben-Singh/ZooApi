package com.zooapi.model;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
public class Habitat {

    private String nombre;
    private String capacidad;
    private int habitatId;
    private List<Animal> animales;

    public Habitat(String nombre, String capacidad, int habitatId) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.animales = new ArrayList<>();
    }
}
