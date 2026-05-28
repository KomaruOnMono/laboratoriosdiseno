package org.example;

public class Paciente {
    private String nombre;
    private String fechaDeLlegada;
    private Urgencia urgencia;

    public enum Urgencia {
        VERDE, AMARILLO, ROJO
    }

    public Paciente(String nombre, String fechaDeLlegada,  Urgencia urgencia) {
        this.nombre = nombre;
        this.fechaDeLlegada = fechaDeLlegada;
        this.urgencia = urgencia;
    }

    public String getNombre(){
        return nombre;
    }

    public Urgencia getUrgencia(){
        return urgencia;
    }

    public int getAnio(){
        String[] parts = this.fechaDeLlegada.split("/");
        return Integer.parseInt(parts[0]);
    }

    public int getMes(){
        String[] parts = this.fechaDeLlegada.split("/");
        return Integer.parseInt(parts[1]);
    }

    public int getDia(){
        String[] parts = this.fechaDeLlegada.split("/");
        return Integer.parseInt(parts[2]);
    }

}



