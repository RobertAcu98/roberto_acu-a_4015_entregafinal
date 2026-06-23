package com.techlab.articulo.model;

public class Articulo {

    private int codigo;
    private String nombre;
    private double  precio;

 public Articulo(){

 }

 public Articulo (int codigo, String nombre, double precio){
    this.codigo=codigo;
    this.nombre=nombre;
    this.precio=precio;
 }

 public int getCodigo() {
    return codigo;
 }

 public String getNombre() {
    return nombre;
 }

 public double getPrecio() {
    return precio;
 }

 public void setCodigo(int codigo) {
    this.codigo = codigo;
 }

 public void setNombre(String nombre) {
    this.nombre = nombre;
 }

 public void setPrecio(double precio) {
    this.precio = precio;
 }


@Override
public String toString() {
    return "Articulo{" +
            "codigo=" + codigo +
            ", nombre='" + nombre + '\'' +
            ", precio=" + precio +
            '}';
}

 




}

