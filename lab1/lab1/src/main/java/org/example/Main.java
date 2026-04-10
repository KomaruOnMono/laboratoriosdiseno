package org.example;

public class Main {
    static void main() {

        ClienteA clienteA = new ClienteA();
        ClienteB clienteB = new ClienteB();
        ConfiguracionSistema instancia1 = clienteA.getConfig();
        ConfiguracionSistema instancia2 = clienteB.getConfig();
        System.out.println("Dirección de memoria instancia1: " + System.identityHashCode(instancia1));
        System.out.println("Dirección de memoria instancia2: " + System.identityHashCode(instancia2));
        if (instancia1 == instancia2) {
            System.out.println("Verificación por hashmaps dió positiva.");
        } else {
            System.out.println("Verificación por hashmaps dió negativa.");
        }

        System.out.println("Número de timeout de instancia1: " + instancia1.getTimeout());
        System.out.println("Número de timeout de instancia2: " + instancia2.getTimeout());
        if(instancia1.getTimeout()==instancia2.getTimeout()){
            System.out.println("Verificación por timeouts dió positiva.");
        } else {
            System.out.println("Verificación por timeouts dió negativa.");
        }

    }
}
