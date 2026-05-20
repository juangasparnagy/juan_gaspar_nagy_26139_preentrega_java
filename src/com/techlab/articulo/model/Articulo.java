package com.techlab.articulo.model;
import com.techlab.articulo.interfaces.Calculable;
import com.techlab.articulo.interfaces.Identificable;

//parecería que no se necesita importar Categoria para que la clase
//la considere válida como parámetro de tipo objeto
//import com.techlab.articulo.model.Categoria;

public abstract class Articulo implements Calculable, Identificable {
    //la AI me tiró que use protected para que las subclases puedan acceder a los
    // atributos, y si los dejo en private no me andan.
    protected int codigo; String nombre; double precio; Categoria categoria;

    public Articulo(int codigo, String nombre, double precio, Categoria categoria){
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
    }
    @Override
    public int getCodigo (){
        return this.codigo;
    }
    public String getNombre (){
        return this.nombre;
    }
    public double getPrecio (){
        return this.precio;
    }
    public Categoria getCategoria (){
        return this.categoria;
    }
    public void setCodigo(int codigo){
        this.codigo = codigo;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setPrecio(double precio){
        this.precio = precio;
    }
    public void setCategoria(Categoria categoria){
        this.categoria = categoria;
    }

    // Estos métodos los tiene que implementar las subclases
    public abstract String getTipoArticulo();
    public abstract String getDetalleEspecifico();
    public static void ImprimirClaseArticulo (){
         System.out.println("método de CLASE (STATIC) de la clase ABSTRACTA Artículo");
    };
    @Override
    public String toString(){
        //"Clase Abstracta Artículo, \n"
        String toStringPropia = "código: "+this.getCodigo() + ", "
         +" "+"nombre:  "+this.getNombre() + ", "
         +" precio: " + this.getPrecio() + ", "
         +" "+this.categoria.toString();
        return toStringPropia;
    }
}
