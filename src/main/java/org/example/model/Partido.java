package org.example.model;

import java.util.Random;

public class Partido {
    private Seleccion local;
    private Seleccion visitante;
    private int golesLocal;
    private int golesVisitante;
    private boolean jugado;

    public Partido(Seleccion local,Seleccion visitante) {
        this.local = local;
        this.visitante=visitante;
        this.jugado=false;
    }
    public void simular(){
        Random ram=new Random();
        int diferencia=local.getNivel()-visitante.getNivel();
        int suerteLocal= ram.nextInt(4);
        int suerteVisitante= ram.nextInt(4);

        if(diferencia>5){
            suerteLocal++;
        }else if(diferencia<-5){
            suerteVisitante++;
        }
        this.golesLocal=Math.max(0,suerteLocal);
        this.golesVisitante=Math.max(0,suerteVisitante);
        this.jugado=true;

        local.sumarGolesFavor(golesLocal);
        local.sumarGolesContra(golesVisitante);
        visitante.sumarGolesFavor(golesVisitante);
        visitante.sumarGolesContra(golesLocal);

        //gana local
        if(golesLocal>golesVisitante){
            local.sumarPuntos(3);
            //gana visitante
        } else if(golesVisitante>golesLocal){
            visitante.sumarPuntos(3);
            //empate
        }else{
            local.sumarPuntos(1);
            visitante.sumarPuntos(1);
        }
    }
    @Override
    public String toString() {
        if (!jugado) {
            return local.getNombre() + " vs " + visitante.getNombre() + " (Pendiente)";
        }
        return String.format("%s %d - %d %s", local.getNombre(), golesLocal, golesVisitante, visitante.getNombre());
    }

    public Seleccion getLocal() {
        return local;
    }

    public void setLocal(Seleccion local) {
        this.local = local;
    }

    public Seleccion getVisitante() {
        return visitante;
    }

    public void setVisitante(Seleccion visitante) {
        this.visitante = visitante;
    }

    public int getGolesLocal() {
        return golesLocal;
    }

    public void setGolesLocal(int golesLocal) {
        this.golesLocal = golesLocal;
    }

    public int getGolesVisitante() {
        return golesVisitante;
    }

    public void setGolesVisitante(int golesVisitante) {
        this.golesVisitante = golesVisitante;
    }

    public boolean isJugado() {
        return jugado;
    }

    public void setJugado(boolean jugado) {
        this.jugado = jugado;
    }
}
