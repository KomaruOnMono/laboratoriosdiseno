package org.example;

public class ClienteB {
    private String username;
    private String password;
    private ConfiguracionSistema config;

    public ClienteB() {
        this.username = "l.diego80";
        this.password = "07031996";
        this.config = ConfiguracionSistema.getInstancia();
    }

    public ConfiguracionSistema getConfig() {
        return config;
    }
}
