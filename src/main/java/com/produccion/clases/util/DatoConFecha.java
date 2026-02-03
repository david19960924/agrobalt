package com.produccion.clases.util;

import java.time.Month;

public class DatoConFecha extends Dato{
    public DatoConFecha(int mes, Integer valor){
        //super(Month.of(mes).name(), valor);
        this.setDatoX(Month.of(mes).name());
        this.setDatoY(valor.floatValue());
    }
}
