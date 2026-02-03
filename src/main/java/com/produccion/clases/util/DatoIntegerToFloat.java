package com.produccion.clases.util;

public class DatoIntegerToFloat extends Dato{
    public DatoIntegerToFloat(String lavel, Integer dato){
        this.setDatoX(lavel);
        this.setDatoY(dato.floatValue());
    }
}
