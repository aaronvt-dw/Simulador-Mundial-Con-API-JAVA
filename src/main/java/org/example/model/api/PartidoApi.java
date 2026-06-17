package org.example.model.api;

import com.google.gson.annotations.SerializedName;

public class PartidoApi {
    @SerializedName("home_team_name_en")
    private String local;
    @SerializedName("away_team_name_en")
    private String visitante;

    @SerializedName("home_score")
    private String golesLocal;

    @SerializedName("away_score")
    private String golesVisitante;

    @SerializedName("finished")
    private String terminado;

    @SerializedName("home_team_label")
    private String etiquetaLocal;

    @SerializedName("away_team_label")
    private String etiquetaVisitante;


    public String getLocal() {
        if(local!=null){
            return local;
        }
        return etiquetaLocal;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getVisitante() {
        if(visitante!=null){
            return visitante;
        }
        return etiquetaVisitante;
    }

    public void setVisitante(String visitante) {
        this.visitante = visitante;
    }

    public String getGolesLocal() {
        return golesLocal;
    }

    public void setGolesLocal(String golesLocal) {
        this.golesLocal = golesLocal;
    }

    public String getGolesVisitante() {
        return golesVisitante;
    }

    public void setGolesVisitante(String golesVisitante) {
        this.golesVisitante = golesVisitante;
    }

    public String getTerminado() {
        return terminado;
    }

    public void setTerminado(String terminado) {
        this.terminado = terminado;
    }
}
