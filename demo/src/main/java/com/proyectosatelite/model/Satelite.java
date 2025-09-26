package com.proyectosatelite.model;

import java.util.ArrayList;
import java.util.List;

public class Satelite {
    private String id;
    private Estado estado;
    private List<Double> mediciones;

    public Satelite(String id, Estado estado){
        this.estado = estado;
        this.id = id;
        mediciones = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public List<Double> getMediciones() {
        return mediciones;
    }

    public void agregarMedicion(Double medicion) {
        this.mediciones.add(medicion);
    }

    @Override
    public String toString(){
        return "Satelite + id: " + id + " Estado: " + estado + "Mediciones: " + mediciones; 
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Satelite satelite = (Satelite)o;
        return id.equals(satelite.id);

    }

    
    
}
