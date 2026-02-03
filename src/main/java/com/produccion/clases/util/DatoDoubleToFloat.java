package com.produccion.clases.util;

public class DatoDoubleToFloat extends Dato {

    public DatoDoubleToFloat(String label, Double valor){
        this.setDatoX(label);
        this.setDatoY(valor.floatValue());
    }
}
