package model;

import java.io.Serializable;

public class Cliente implements Serializable {

    private static final long serialVersionUID = 2025L;
    private int id;
    private String nombre;
    private String correo;

    //Constructor sin nada

    public Cliente() {
    }

    //Constructor completo

    public Cliente(int id, String nombre, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
    }

    // GETTER AND SETTER
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    //TO STRING

    @Override
    public String toString() {
        return String.format("%d,%s,%s,",id,nombre,correo);
    }
}
