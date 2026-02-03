/**
 * 
 */

class Navegador{
    constructor(sizeEsperado, indicador, botonSig, botonAnt){
        this.sizeEsperado = sizeEsperado;
        this.indicador = indicador;
        this.botonSig = botonSig;
        this.botonAnte = botonAnt;
    }

    analizarDatos(arregloSize, index){
        this.botonAnte.style.display = "none";
        this.botonSig.style.display = "none";
        this.indicador.textContent = index;

        if(arregloSize < this.sizeEsperado & index == 1){
            //no habilitar el boton siguiente ni el boton anterior
        }
        if(arregloSize == this.sizeEsperado & index == 1){
            this.botonSig.style.display = "block";
        }

        if(arregloSize == this.sizeEsperado & index > 1){
            this.botonAnte.style.display = "block";
            this.botonSig.style.display = "block";
        }

        if(arregloSize < this.sizeEsperado & index > 1){
             this.botonAnte.style.display = "block";
        }
    }
}

function actualizarNavegador(arregloSize, index,sizeEsperado, indicador, botonSig, botonAnte){
    botonAnte.style.display = "none";
    botonSig.style.display = "none";
    indicador.textContent = index;

    if(arregloSize < sizeEsperado & index == 1){
           //no habilitar el boton siguiente ni el boton anterior
    }
    if(arregloSize == sizeEsperado & index == 1){
         botonSig.style.display = "block";
    }

    if(arregloSize == sizeEsperado & index > 1){
         botonAnte.style.display = "block";
         botonSig.style.display = "block";
    }

    if(arregloSize < sizeEsperado & index > 1){
         botonAnte.style.display = "block";
    }
}

