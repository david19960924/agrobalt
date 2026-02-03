package com.produccion.clases.util;

import java.time.Month;

public class BalanceMensual extends BalanceAnual{
    private int mes;


    public BalanceMensual(float ingreso, float costos, int mes, int año) {
        super(ingreso, costos, año);
        this.mes = mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getMes() {
        return mes;
    }

    public String getNombreMes(){
        return Month.of(mes).name();
    }

    @Override
    public String toString() {
        return "BalanceMensual{" +
                "ingreso=" + ingreso +
                ", costos=" + costos +
                ", mes=" + mes +
                ", año=" + año +
                '}';
    }
}
