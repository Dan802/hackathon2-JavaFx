package com.example.javafxapp;

import java.util.ArrayList;

public class Agenda extends Contacto {
    ArrayList<Contacto> contactos = new ArrayList<>();
    int maximoLista = 10;

    public Agenda(String nombre, String apellido, long telefono, ArrayList<Contacto> contactos) {
        super(nombre, apellido, telefono);
        this.contactos = contactos;
    }

    public void setMaximoLista(int maximoLista) {
        if (maximoLista >= 1) {
            this.maximoLista = maximoLista;
        }
    }

    public int getMaximoLista() {
        return maximoLista;
    }

    public ArrayList<Contacto> getContactos() {
        return contactos;
    }

    //1. añadir contacto
    public String anadirContacto(Contacto c) {
        if (c == null || datosVacios(c)) {
            return "No se pudo agregar el contacto. Ingrese todos los datos.";
        }

        if (existeContacto(c)) {
            return "El contacto ya existe.";
        }

        contactos.add(c);
        return "Se añadio exitosamente el contacto a su agenda.\n" + c.mostrar();
    }

    // verificar que los datos no esten vacios
    private boolean datosVacios(Contacto c) {
        String nombre = c.getNombre();
        String apellido = c.getApellido();
        boolean vacio = false;

        if (nombre == null || apellido == null || nombre.trim().isEmpty() || apellido.trim().isEmpty()) {
            vacio = true;
        }

        return vacio;
    }

    // 2. existe contacto
    public boolean existeContacto(Contacto c) {
        for (Contacto con : contactos) {
            if (con.getNombre().equalsIgnoreCase(c.nombre) && con.getApellido().equalsIgnoreCase(c.apellido)) {
                return true;
            }
        }
        return false;
    }

    // 3. listar contactos
    public ArrayList<Contacto> listarContactos() {
        // Sort contacts alphabetically
        for (int i = 0; i < contactos.size() - 1; i++) {
            for (int j = i + 1; j < contactos.size(); j++) {
                Contacto c1 = contactos.get(i);
                Contacto c2 = contactos.get(j);
                if (c1.getNombre().compareToIgnoreCase(c2.getNombre()) > 0 ||
                        (c1.getNombre().equalsIgnoreCase(c2.getNombre()) &&
                                c1.getApellido().compareToIgnoreCase(c2.getApellido()) > 0)) {
                    contactos.set(i, c2);
                    contactos.set(j, c1);
                }
            }
        }
        return new ArrayList<>(contactos);
    }

    // 4. Buscar contacto
    public ArrayList<Contacto> buscaContacto(String buscarNombre) {
        ArrayList<Contacto> encontrados = new ArrayList<>();
        for (Contacto contacto : contactos) {
            if (contacto.getNombre().equalsIgnoreCase(buscarNombre)) {
                encontrados.add(contacto);
            }
        }
        return encontrados;
    }

    // 5. Eliminar contacto
    public String eliminarContacto(String eliminarNombre, String eliminarApellido) {
        for (Contacto contacto : contactos) {
            if (contacto.getNombre().equalsIgnoreCase(eliminarNombre)
                    && contacto.getApellido().equalsIgnoreCase(eliminarApellido)) {
                contactos.remove(contacto);
                return "El contacto " + eliminarNombre + " " + eliminarApellido + " ha sido eliminado";
            }
        }
        return "Contacto no existe";
    }

    // 6. Modificar teléfono
    public String modificarTelefono(String nombre, String apellido, long nuevoTelefono) {
        for (Contacto contacto : contactos) {
            if (contacto.getNombre().equalsIgnoreCase(nombre) &&
                    contacto.getApellido().equalsIgnoreCase(apellido)) {
                contacto.setTelefono(nuevoTelefono);
                return "Se cambió el teléfono exitosamente";
            }
        }
        return "El contacto no existe";
    }

    // 7. Verificar si la agenda está llena
    public boolean agendaLlena() {
        return contactos.size() >= maximoLista;
    }

    // 8. Espacios disponibles
    public int espacioDisponible() {
        return maximoLista - contactos.size();
    }
}

