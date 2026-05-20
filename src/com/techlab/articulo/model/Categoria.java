package com.techlab.articulo.model;
import com.techlab.articulo.interfaces.Identificable;

public class Categoria implements Identificable {
    private String nombre;
    private String descripcion;
    private int codigo;

    public Categoria(String nombre, int codigo, String descripcion){
        this.nombre = nombre;
        this.codigo = codigo;
        this.descripcion = descripcion;
    }
    public String getNombre(){
        return this.nombre;
    }
    @Override
    public int getCodigo(){
        return this.codigo;
    }
    public String getDescripcion(){
        return this.descripcion;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setCodigo(int codigo){
        this.codigo = codigo;
    }
    public void setDescripcion(String descripcion){
        this.descripcion = descripcion;
    }    
    @Override
    public String toString(){
        return "Categoría: " + this.nombre
        +" "+ "código: " + String.valueOf(this.codigo)
        +" "+ "descripción (categoría): " + this.descripcion;
    }
}
