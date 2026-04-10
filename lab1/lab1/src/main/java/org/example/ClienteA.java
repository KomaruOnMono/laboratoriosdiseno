package org.example;

public class ClienteA {
    private String username;
    private String password;
    private ConfiguracionSistema config;

    public ClienteA() {
        this.username = "profeRojas";
        this.password = "123quesitostop";
        this.config = ConfiguracionSistema.getInstancia();
    }

    public ConfiguracionSistema getConfig() {
        return config;
    }

}
