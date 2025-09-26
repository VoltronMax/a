package com.proyectosatelite.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.proyectosatelite.excepciones.SateliteNoEncontradoException;
import com.proyectosatelite.model.Estado;
import com.proyectosatelite.model.Satelite;

public class ControlRadiacionService {

    private Map<String, Satelite> satelites;

    public ControlRadiacionService(){
        satelites = new HashMap<>();
    }

    public void coleccionarSatelites(Satelite e){
        satelites.put(e.getId(), e);
    }

    public Estado consultarEstado(String key) throws SateliteNoEncontradoException{
        Satelite satelite = satelites.get(key);
        if (satelite != null){
            return satelite.getEstado();
        }
        throw new SateliteNoEncontradoException("Satelite no encontrado");
    }

    public List<Double> consultarHistorial(String id) throws SateliteNoEncontradoException{
        Satelite s = satelites.get(id);
        if(s!=null){
            return s.getMediciones();
        }
        throw new SateliteNoEncontradoException("Satelite no encontrado");
    }

    public boolean agregarMedicion(String id, double medicion) throws SateliteNoEncontradoException{
        Satelite s = satelites.get(id);
        if(s!=null){
            s.agregarMedicion(medicion);
            return true;
        }
        throw new SateliteNoEncontradoException("No se encontro un satelite para agregar la medicion");
    }

    public void cambiarEstado(String id, Estado e) throws SateliteNoEncontradoException{
        buscarSatelite(id).setEstado(e);

    }

    private Satelite buscarSatelite(String id) throws SateliteNoEncontradoException{
        Satelite s = satelites.get(id);
        if(s!=null){
            return s;
        }
        throw new SateliteNoEncontradoException("Satelite no encontrado");
    }
}
