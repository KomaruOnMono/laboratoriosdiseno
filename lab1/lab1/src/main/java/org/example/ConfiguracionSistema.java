package org.example;

import java.util.Random;

public class ConfiguracionSistema {
    private String urlBase;
    private int puerto;
    private int timeout;
    private static ConfiguracionSistema instanciaUnica;


    private ConfiguracionSistema(){
        this.urlBase = "jdbc:postgresql://localhost:5432/lab1";
        this.puerto = 8080;
        Random rand = new Random();
        this.timeout = rand.nextInt(50000); //un número random para el timeout, lo usaremos para comparar instancias
        System.out.println("Inicializando configuración");
    }

    public static ConfiguracionSistema getInstancia(){ //lazy initialization
        if (instanciaUnica == null) {
            instanciaUnica = new ConfiguracionSistema();
        }
        return instanciaUnica;
    }

    public String getUrl(){
        return urlBase;
    }

    public int getPuerto(){
        return puerto;
    }

    public int getTimeout(){
        return timeout;
    }
}
