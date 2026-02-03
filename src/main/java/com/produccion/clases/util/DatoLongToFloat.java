package com.produccion.clases.util;

public class DatoLongToFloat extends Dato{
    public DatoLongToFloat(String lavel, Long dato){
        this.setDatoX(lavel);
        this.setDatoY(dato.floatValue());
    }
}
