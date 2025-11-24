package com.construmade.accesos;

public class Acceso {
    private int id;
    private String cc;
    private String nombre;
    private String perfil;

    public Acceso() {}

    public Acceso(int id, String cc, String nombre, String perfil) {
        this.id = id;
        this.cc = cc;
        this.nombre = nombre;
        this.perfil = perfil;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCc() { return cc; }
    public void setCc(String cc) { this.cc = cc; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getPerfil() { return perfil; }
    public void setPerfil(String perfil) { this.perfil = perfil; }
}

