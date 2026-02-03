/**
 * 
 */
class GraficoBar2d{
    constructor(titulo, text, elemento, coloreador){
        this.ctx = document.getElementById(elemento).getContext('2d');
        this.text = text;
        this.titulo = titulo;
        this.coloreador = coloreador;
        this.myChart = undefined;
    }

    graficar(data){
        if(this.myChart != undefined){
            this.myChart.destroy();
        }
        this.myChart = new Chart(this.ctx, {
        		type: 'bar',
        		data: {
        			labels: data.map(item => item.datoX),
        			datasets: [{
        				label: this.titulo,
        				data: data.map(item => item.datoY),
        				backgroundColor: this.coloreador.generar(data.length),
        				borderWidth: 1
        			}]
        		},
        		options: {
        			scales: {
        				y: {
        					beginAtZero: true
        				}
        			},
        			plugins: {
        				title: {
        					display: true,
        					text: this.text
        				},
        				legend: {
        					display: true
        				}
        			}
        		}
        	});
    }

}

class RandomColor{
    constructor(){}

    generar(cantidad){
           let backgroundColors = [];
           let r,g,b;
                for (var i = 0; i < cantidad; i++) {
                      r = Math.floor(Math.random() * 256);
                      g = Math.floor(Math.random() * 256);
                      b = Math.floor(Math.random() * 256);
                      backgroundColors.push("rgb(" + r + "," + g + "," + b + ")");
                }
           return backgroundColors;
   }
}

class UnicoColor{
    constructor(){}

    generar(cantidad){
        return 'rgba(54, 162, 235, 1)';
    }
}

function graficar(data, idchart, titulo, text) {
	var backgroundColors = [];
	for (var i = 0; i < data.length; i++) {
		backgroundColors.push(getRandomColor());
	}

	var ctx = document.getElementById(idchart).getContext('2d');
	var myChart = new Chart(ctx, {
		type: 'bar',
		data: {
			labels: data.map(item => item.datoX),
			datasets: [{
				label: titulo,
				data: data.map(item => item.datoY),
				backgroundColor: backgroundColors,
				borderWidth: 1
			}]
		},
		options: {
			scales: {
				y: {
					beginAtZero: true
				}
			},
			plugins: {
				title: {
					display: true,
					text: text
				},
				legend: {
					display: true
				}
			}
		}
	});
	
	return myChart;
}

function graficarLine(data, idchart, titulo, text){

    	var ctx = document.getElementById(idchart).getContext('2d');
    	var myChart = new Chart(ctx, {
    		type: 'line',
    		data: {
    			labels: data.map(item => item.datoX),
    			datasets: [{
    				label: titulo,
    				data: data.map(item => item.datoY),
    				 backgroundColor: 'rgba(0, 123, 255, 0.2)',  // Color de fondo único
                     borderColor: 'rgba(0, 123, 255, 1)',
    				borderWidth: 1
    			}]
    		},
    		options: {
    			scales: {
    				y: {
    					beginAtZero: true
    				}
    			},
    			plugins: {
    				title: {
    					display: true,
    					text: text
    				},
    				legend: {
    					display: false
    				}
    			}
    		}
    	});

    	return myChart;
}

function getRandomColor() {
	var r = Math.floor(Math.random() * 256);
	var g = Math.floor(Math.random() * 256);
	var b = Math.floor(Math.random() * 256);
	return "rgb(" + r + "," + g + "," + b + ")";
}
