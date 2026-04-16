package com.PARCIAL1.SIS414.dto.v1;

public class Curso {

    private Long id;
    private String nombre;
    private int duracion;
    private String nivel;
    private String instructor;
    private double costo;


    public Curso() {}

    public Curso(Long id, String nombre, int duracion, String nivel, String instructor, double costo) {
        this.id = id;
        this.nombre = nombre;
        this.duracion = duracion;
        this.nivel = nivel;
        this.instructor = instructor;
        this.costo = costo;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getDuracion() { return duracion; }
    public void setDuracion(int duracion) { this.duracion = duracion; }

    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }

    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }

    public double getCosto() { return costo; }
    public void setCosto(double costo) { this.costo = costo; }
}
