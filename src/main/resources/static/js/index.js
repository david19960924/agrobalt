
var myChart; //grafico del los balances mensuales
var myChartPedidos;  //grafico detallado del los pedidos
var myChartInsumos; //grafico detallado de los insumos
var myChartNumPedidos;
var myChartActividades;
var myChartCliente;
var produccion;

function establecerDatosIniciales() {
	let año_actual = new Date().getFullYear();
	for (; año_actual > 2020; año_actual--) {
		$("#select-year").append('<option value="' + año_actual + '">' + año_actual + '</option>');
	}
}

function graficarBalanceMensualesBy() {
	let año = $('#select-year').val();

	//en la respuesta falta status
	$.get("/rest/balances/" + año, function (data, status) {
		let idchart = 'myChart';
		let text = "Balance año ";

		if (myChart != undefined) {
			myChart.destroy();
		}

		var ctx = document.getElementById(idchart).getContext('2d');
		myChart = new Chart(ctx, {
			type: 'bar',

			// Configurar los datos del gráfico
			data: {
				labels: data.map(item => item.nombreMes),
				datasets: [
					{
						label: 'Ingresos',
						data: data.map(item => item.ingreso),
						backgroundColor: 'rgba(255, 99, 132, 0.2)', // Color de fondo de las barras
						borderColor: 'rgba(255, 99, 132, 1)', // Color del borde de las barras
						borderWidth: 1 // Ancho del borde de las barras
					},
					{
						label: 'Costos',
						data: data.map(item => item.costos),
						backgroundColor: 'rgba(54, 162, 235, 0.2)',
						borderColor: 'rgba(54, 162, 235, 1)',
						borderWidth: 1
					},
					{
						label: 'Ganancia',
						data: data.map(item => item.ganancias),
						backgroundColor: 'rgba(82, 183, 136, 0.2)',
						borderColor: 'rgba(82, 183, 136, 1)',
						borderWidth: 1
					}
				]
			},

			// Configurar las opciones del gráfico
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

		$.get("/rest/produccion/" + año, function (data, status) {
			console.log(año);
			produccion.graficar(data);
		});

		// Agregar un evento de clic a la instancia del gráfico
		myChart.canvas.addEventListener('click', function (event) {
			var activeBars = myChart.getElementsAtEventForMode(event, 'index', { intersect: true });

			if (activeBars.length > 0) {
				buscarDatos(año, activeBars[0]._index + 1);
			}
		});

	});
}

function graficarBalancesPorAño() {
	$.get("/rest/balances", function (data, status) {

		let idchart = 'myChartAnual';

		var ctx = document.getElementById(idchart).getContext('2d');
		let text = "Balance año ";
		// Crear el objeto Chart y configurar el tipo de gráfico
		var mychart = new Chart(ctx, {
			type: 'bar',

			// Configurar los datos del gráfico
			data: {
				labels: data.map(item => item.año),
				datasets: [
					{
						label: 'Ingresos',
						data: data.map(item => item.ingreso),
						backgroundColor: 'rgba(255, 99, 132, 0.2)', // Color de fondo de las barras
						borderColor: 'rgba(255, 99, 132, 1)', // Color del borde de las barras
						borderWidth: 1 // Ancho del borde de las barras
					},
					{
						label: 'Costos',
						data: data.map(item => item.costos),
						backgroundColor: 'rgba(54, 162, 235, 0.2)',
						borderColor: 'rgba(54, 162, 235, 1)',
						borderWidth: 1
					},
					{
						label: 'Ganancia',
						data: data.map(item => item.ganancias),
						backgroundColor: 'rgba(82, 183, 136, 0.2)',
						borderColor: 'rgba(82, 183, 136, 1)',
						borderWidth: 1
					}
				]
			},

			// Configurar las opciones del gráfico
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
	});

}


/*cargar tablas*/
function buscarDatos(año, mes) {

	$.get("/rest/pedidos/acumulados?año=" + año + "&mes=" + mes, function (data, status) {
		mostrarPedidosDelMes(data);
	});

	$.get("/rest/insumos/costosporinsumoañoymes?año=" + año + "&mes=" + mes, function (data, status) {
		mostrarInsumosDelMes(data);
	});

	$.get("/rest/actividades/datos?año=" + año + "&mes=" + mes, function (data, status) {

		graficarActividades(data);
	});

	$.get("/rest/clientes/ingreso?año=" + año + "&mes=" + mes, function (data, status) {
		cargarGraficoCliente(data);
	});

}

function graficarActividades(data) {
	if (myChartActividades != undefined) {
		myChartActividades.destroy();
	}
	myChartActividades = graficar(data, 'myChartActividades', 'Actividades', 'Actividades');
}

function mostrarPedidosDelMes(data) {

	let items = [];
	let numPedidos = [];
	//$("#tablepedidos tbody").empty();

	//let fila;
	$.each(data, function (i, item) {
		//fila = "<tr><td>" + item[0] +"</td><td>" + item[1] + "</td><td>" + item[2] + "</td></tr>";
		//$("#tablepedidos tbody").append(fila);

		items.push({
			datoX: item[0],
			datoY: item[2]
		});

		numPedidos.push({
			datoX: item[0],
			datoY: item[1]
		});

	});

	if (myChartPedidos != undefined) {
		myChartPedidos.destroy();
		myChartNumPedidos.destroy();
	}

	myChartPedidos = graficar(items, "myChartPedidos", "ingreso por pedidos", "ingreso por pedidos");
	myChartNumPedidos = graficar(numPedidos, "myChartNumPedidos", "ingreso por pedidos", "ingreso por pedidos");
}

function cargarGraficoCliente(data) {
	if (myChartCliente != undefined) {
		myChartCliente.destroy();
	}

	const titulo = 'Ingreso';
	const text = 'Cliente / ingreso';

	myChartCliente = graficar(data, 'myChartCliente', titulo, text);
}

function mostrarInsumosDelMes(data) {

	let items_insumos = [];

	$.each(data, function (i, item) {

		item[0] += "(" + item[1] + ")";
		items_insumos.push({
			datoX: item[0],
			datoY: item[2]
		});
	});

	if (myChartInsumos != undefined) {
		myChartInsumos.destroy();
	}

	myChartInsumos = graficar(items_insumos, "myChartInsumos", "Costos por insumo", "ingreso por costos por insumo");
}


