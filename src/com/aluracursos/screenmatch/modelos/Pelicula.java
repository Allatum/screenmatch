package com.aluracursos.screenmatch.modelos;

import com.aluracursos.screenmatch.calculos.Clasificacion;

public class Pelicula extends Titulo implements Clasificacion {
    private String director;

    public String getSirector() {
        return director;
    }

    public static void main(String[] args) {

    }

    @Override
    public int getClasificacion() {
        return (int) (calculaMedia() / 2);
    }
}