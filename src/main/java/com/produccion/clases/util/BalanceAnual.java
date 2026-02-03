package com.produccion.clases.util;

public class BalanceAnual {
    protected float ingreso;
    protected float costos;
    protected int año;

    public BalanceAnual(float ingreso, float costos, int año) {
        this.ingreso = ingreso;
        this.costos = costos;
        this.año = año;
    }

    public float getIngreso() {
        return ingreso;
    }

    public void setIngreso(float ingreso) {
        this.ingreso = ingreso;
    }

    public float getCostos() {
        return costos;
    }

    public void setCostos(float costos) {
        this.costos = costos;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public float getGanancias(){
        return (ingreso - costos);
    }

    @Override
    public String toString() {
        return "BalanceAnual{" +
                "ingreso=" + ingreso +
                ", costos=" + costos +
                ", año=" + año +
                '}';
    }
}
