package com.techlab.articulo.model;
//Al parecer no es necesario importar Articulo. 
//import com.techlab.articulo.model.Articulo;

public class ArticuloAlimenticio extends Articulo {
    private int diasVencimiento;
    private String tipoArticulo;
    private String detalleEspecifico;

    public ArticuloAlimenticio(int codigo, String nombre, double precio, Categoria categoria, int diasVencimiento, String detalleEspecifico){
        super(codigo, nombre, precio, categoria );
        this.diasVencimiento = diasVencimiento;
        this.detalleEspecifico = detalleEspecifico;
        tipoArticulo = "Articulo Alimenticio";
    }

    public int getDiasVencimiento(){
        return this.diasVencimiento;
    }
    public void setDiasVencimiento(int diasVencimiento){
         this.diasVencimiento = diasVencimiento;
    }

    public static void ImprimirClaseArticuloAlimenticio (){
      System.out.println("método de CLASE (STATIC) de la clase Artículo Alimenticio");
    };

    @Override
    public String getTipoArticulo() {
       return tipoArticulo;
    }
    @Override
    public String getDetalleEspecifico() {
       return this.detalleEspecifico;
    }
    @Override
    public String toString(){
       return super.toString()
        +", días de caducidad: " + String.valueOf(this.getDiasVencimiento())
        +" "+", detalle: " +this.getDetalleEspecifico()
        +" "+", tipo de artículo: " +this.getTipoArticulo()
        +" "+", PrecioFinal: " +this.calcularPrecioFinal();
     }
     @Override
     public double calcularPrecioFinal(){
        return (this.getDiasVencimiento() < 4 ? this.getDiasVencimiento() * 0.8 : this.getDiasVencimiento());
     }
}