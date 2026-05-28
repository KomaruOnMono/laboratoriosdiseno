package org.example;

import java.util.Scanner;

import static org.example.Paciente.Urgencia.*;

public class Main {
    public static void main(String[] args) {
        Hospital hospital = new Hospital();
        System.out.println("Prueba de Iterator.");
        System.out.println("Se guardarán usuarios y se ordenarán por prioridad dinámicamente.");
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nOpciones:");
            System.out.println("1. Registrar un paciente");
            System.out.println("2. Consultar paciente actual");
            System.out.println("3. Siguiente paciente en la cola");
            System.out.println("4. Anterior paciente en la cola");
            int option = sc.nextInt();
            sc.nextLine();

            if (option == 1) {
                System.out.println("Ingrese el nombre del paciente:");
                String name = sc.nextLine();
                System.out.println("Indique la fecha de entrada del paciente (YYYY/MM/DD):");
                String date = sc.nextLine();

                System.out.println("Ingrese su nivel de prioridad:");
                System.out.println("1. (Verde) Poco urgente");
                System.out.println("2. (Amarillo) Urgente");
                System.out.println("3. (Rojo) Muy urgente");

                Paciente.Urgencia urgencia = VERDE;
                boolean selecting = true;
                while (selecting) {
                    int priority = sc.nextInt();
                    if (priority == 1) {
                        urgencia = VERDE;
                        selecting = false;
                    } else if (priority == 2) {
                        urgencia = AMARILLO;
                        selecting = false;
                    } else if (priority == 3) {
                        urgencia = ROJO;
                        selecting = false;
                    } else {
                        System.out.println("Opción inválida para nivel de urgencia. Intente de nuevo:");
                    }
                }
                sc.nextLine();
                Paciente paciente = new Paciente(name, date, urgencia);
                hospital.insert(paciente);
                System.out.println("Paciente registrado. Lista actual:");
                for (Paciente p : hospital.getListaEspera()) {
                    System.out.println("  - " + p.getNombre() + " [" + p.getUrgencia() + "]");
                }
            } else if (option == 2) {
                hospital.current();
            } else if (option == 3) {
                hospital.next();
            } else if (option == 4) {
                hospital.previous();
            } else {
                System.out.println("Opción no permitida.");
            }
        }
    }
}