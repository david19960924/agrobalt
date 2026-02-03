function registrarProducto(){
    let nombre = $("#id_nombre").val();
	let nombre_gondola = $("#id_nombre_gondola").val();
    let tipocultivo = $("#id_tipo_cultivo").val();

	var producto = {
		nombre: nombre,
		nombre_gondola: nombre_gondola,
		tipo_cultivo: tipocultivo
	}

	console.log(producto);

	fetch('/rest/productos/registrar', {
		method: 'POST',
		headers: {
			'Content-Type': 'application/json'
		},
		body: JSON.stringify(producto)
	}).then(function (response) {

		if (!response.ok) {
			throw new Error('Error en la respuesta del servidor');
		}
		return response.text();
	})
		.then(function (texto) {
			//window.location.href = texto;
		})
		.catch(function (error) {
			//alert(error.message);
		});
}

function cargarProductos(){
    $.get("/rest/productos", function(data, status) {
        $("#table tbody").empty();
        console.log(data);
        $.each(data, function(i, item) {
        	$("#table tbody").append("<tr><td>" + item.id+"</td><td>" +item.nombre +"</td><td>" +item.nombre_gondola +
        	"</td><td>" + item.tipocultivo + "</td></tr>");
        });

    });
}

function cargarCultivos(){
    $.get("/rest/plantas", function(data, status) {

        $.each(data, function(i, item) {
                   $("#id_tipo_cultivo").append('<option value="' + item.id + '">' + item.nombre + '</option>');
        });


    });
}

/*graficos*/
/**grafico dinamico */
var myChart;
var myChartIngresos;

function cargarGrafico(año) {
	if (myChart != undefined) {
		myChart.destroy();
		console.log('destruyendo chart');
	}

	const titulo = 'Productos';
	const text = 'Productos / Cantidad';

	$.get("/rest/productos/pedidos", function(data, status) {
		myChart =  graficar(data, 'myChart', titulo, text);

	});
}

function cargarGraficoIngresos(){
        const titulo = 'Ingreso - Producto';
    	const text = 'Productos / Cantidad';

    	$.get("/rest/productos/ingresos", function(data, status) {
    		myChart =  graficar(data, 'myChartIngresos', titulo, text);

    	});
}

function abrirModal() {
	var fechaActual = new Date().toISOString().slice(0, 10);

	// Establece la fecha actual como valor predeterminado del campo de entrada de fecha
	//document.getElementById("idfecha").value = fechaActual;

	let modal = $("#modalregistrar");
	modal.show(500);
}

function cerrarModal() {
	let modal = $(".modal");
	modal.hide();
}

