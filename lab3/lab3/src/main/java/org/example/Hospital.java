package org.example;

import java.util.ArrayList;
import java.util.List;

public class Hospital implements Iterator {
    private List<Paciente> listaEspera;
    private int currIndex;

    public Hospital() {
        currIndex = 0;
        listaEspera = new ArrayList<Paciente>();
    }

    public List<Paciente> getListaEspera() {
        return this.listaEspera;
    }

    @Override
    public boolean hasPrevious() {
        return this.currIndex > 0;
    }

    @Override
    public boolean hasNext() {
        return this.currIndex < this.listaEspera.size() - 1;
    }

    public Paciente previous() {
        if (hasPrevious()) {
            currIndex--;
            System.out.println("El paciente en la posición " + (currIndex + 1) + " es " + listaEspera.get(currIndex).getNombre());
            return this.listaEspera.get(currIndex);
        } else {
            System.out.println("Esta es la primera persona en la lista...");
            return this.listaEspera.get(currIndex);
        }
    }

    public Paciente next() {
        if (hasNext()) {
            currIndex++;
            System.out.println("El paciente en la posición " + (currIndex + 1) + " es " + listaEspera.get(currIndex).getNombre());
            return this.listaEspera.get(currIndex);
        } else {
            System.out.println("Esta es la última persona en la lista...");
            return this.listaEspera.get(currIndex);
        }
    }

    public Paciente current() {
        if (listaEspera.isEmpty()) {
            System.out.println("No hay pacientes en la lista.");
            return null;
        }
        System.out.println("El paciente en la posición " + (currIndex + 1) + " es " + listaEspera.get(currIndex).getNombre());
        return this.listaEspera.get(currIndex);
    }

    public void insert(Paciente paciente) {
        if (this.listaEspera.isEmpty()) {
            this.listaEspera.add(paciente);
            return;
        }

        int rojo = 0;
        int amarillo = 0;

        int l = -1;
        int r = -1;

        for (int i = 0; i < this.listaEspera.size(); i++) {
            Paciente.Urgencia u = listaEspera.get(i).getUrgencia();
            if (u == Paciente.Urgencia.ROJO)    rojo++;
            if (u == Paciente.Urgencia.AMARILLO) amarillo++;

            if (u == paciente.getUrgencia()) {
                if (l == -1) l = i;
                r = i + 1;
            }
        }

        if (l == -1) {
            if (paciente.getUrgencia() == Paciente.Urgencia.ROJO) {
                this.listaEspera.add(0, paciente);
            } else if (paciente.getUrgencia() == Paciente.Urgencia.AMARILLO) {
                this.listaEspera.add(rojo, paciente);
            } else {
                this.listaEspera.add(rojo + amarillo, paciente);
            }
            return;
        }
        int anio = paciente.getAnio();
        int mes  = paciente.getMes();
        int dia  = paciente.getDia();

        boolean inserted = false;
        for (int j = l; j < r; j++) {
            Paciente existing = listaEspera.get(j);
            if (existing.getAnio() > anio ||
                    (existing.getAnio() == anio && existing.getMes() > mes) ||
                    (existing.getAnio() == anio && existing.getMes() == mes && existing.getDia() > dia)) {
                listaEspera.add(j, paciente);
                inserted = true;
                break;
            }
        }
        if (!inserted) {
            listaEspera.add(r, paciente);
        }
    }
}