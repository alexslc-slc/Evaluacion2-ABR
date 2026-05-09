package com.techglobal.model;

public class Cliente {
    private String ruc;
    private String razonSocial;
    private String fechaRegistro;
    private String idRubro;
    private String fuente; // TXT | MONGO | MYSQL

    public Cliente() {}

    public Cliente(String ruc, String razonSocial, String fechaRegistro,
                   String idRubro, String fuente) {
        this.ruc = ruc;
        this.razonSocial = razonSocial;
        this.fechaRegistro = fechaRegistro;
        this.idRubro = idRubro;
        this.fuente = fuente;
    }

    public String getRuc()            { return ruc; }
    public void   setRuc(String v)    { this.ruc = v; }

    public String getRazonSocial()         { return razonSocial; }
    public void   setRazonSocial(String v) { this.razonSocial = v; }

    public String getFechaRegistro()         { return fechaRegistro; }
    public void   setFechaRegistro(String v) { this.fechaRegistro = v; }

    public String getIdRubro()         { return idRubro; }
    public void   setIdRubro(String v) { this.idRubro = v; }

    public String getFuente()         { return fuente; }
    public void   setFuente(String v) { this.fuente = v; }
}
