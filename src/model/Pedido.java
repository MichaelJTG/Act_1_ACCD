package model;

import java.io.Serializable;

public class Pedido implements Serializable {

    private static final long serialVersionUID = 2026L;
    private int id;
    private int idCliente;
    private String producto;
    private int cantidad;

    public Pedido() {
    }

    public Pedido(int id, int idCliente, String producto, int cantidad) {
        this.id = id;
        this.idCliente = idCliente;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public int getId() {
        return id;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public String getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return String.format("%d,%d,%s,%d",id,idCliente,producto,cantidad);

    }
}
