package com.techlab.articulo.model;
//Al parecer no es necesario importar Articulo. 
//import com.techlab.articulo.model.Articulo;

public class ArticuloElectronico extends Articulo {
    private int diasGarantia;
    private String tipoArticulo;
    private String detalleEspecifico;

    public ArticuloElectronico(int codigo, String nombre, double precio, Categoria categoria, int diasGarantia, String detalleEspecifico){
        super(codigo, nombre, precio, categoria );
        this.diasGarantia = diasGarantia;
        this.detalleEspecifico = detalleEspecifico;
        this.tipoArticulo = "Articulo Electronico";
    }

    public int getDiasGarantia(){
        return this.diasGarantia;
    }
    public void setDiasGarantia(int diasGarantia){
         this.diasGarantia = diasGarantia;
    }

    public void setTipoArticulo(String tipoArticulo){
         this.tipoArticulo = tipoArticulo;
    }
    public static void ImprimirClaseArticuloElectronico (){
         System.out.println("método de CLASE (STATIC) de la clase Artículo Electrónico");
    };

    @Override
    public String getTipoArticulo() {
       return this.tipoArticulo;
    }
    @Override
    public String getDetalleEspecifico() {
       return this.detalleEspecifico;
    }

    //falta completar toString()
    @Override
     public String toString(){
      //me dice que nombre es visible, pero codigo no, no entiendo porqué
        return super.toString()
        +", garantía: " + String.valueOf(this.getDiasGarantia())
        +" "+", detalle: " +this.getDetalleEspecifico()
        +" "+", tipo de artículo: " +this.getTipoArticulo()
        +" "+", PrecioFinal: " +this.calcularPrecioFinal();
     }
    @Override
     public double calcularPrecioFinal(){
        //uso ternario estilo React.
        return this.getDiasGarantia()> 12 ? (this.precio * 1.2) : this.precio;
     }
    
}
