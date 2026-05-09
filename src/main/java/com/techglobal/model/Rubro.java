package com.techglobal.model;

public class Rubro {
    private String idRubro;
    private String descripcion;
    private String sector;
    private String nivelRiesgo; // alto | medio | bajo
    private String fuente;      // TXT | MONGO | MYSQL

    public Rubro() {}

    public Rubro(String idRubro, String descripcion, String sector,
                 String nivelRiesgo, String fuente) {
        this.idRubro = idRubro;
        this.descripcion = descripcion;
        this.sector = sector;
        this.nivelRiesgo = nivelRiesgo;
        this.fuente = fuente;
    }

    public String getIdRubro()         { return idRubro; }
    public void   setIdRubro(String v) { this.idRubro = v; }

    public String getDescripcion()         { return descripcion; }
    public void   setDescripcion(String v) { this.descripcion = v; }

    public String getSector()         { return sector; }
    public void   setSector(String v) { this.sector = v; }

    public String getNivelRiesgo()         { return nivelRiesgo; }
    public void   setNivelRiesgo(String v) { this.nivelRiesgo = v; }

    public String getFuente()         { return fuente; }
    public void   setFuente(String v) { this.fuente = v; }
}
