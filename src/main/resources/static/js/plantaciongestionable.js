/**
 * 
 */
var contador = 0;

/*gestion de actividades*/
function cargarDatos() {
	let id = $("#idplantacion").text();
	$.get("/rest/plantacionesgestion/" + id, function (data, status) {
		cargarTablaActividades(data);
		contador++;
		balance();
	});
}

function cargarTablaActividades(data) {

	$("#table tbody").empty();
	$.each(data, function (i, item) {
		//id-actividad-tiempo-fecha
		$("#table tbody").append("<tr><td>" + item.id + "</td><td>" + item.trabajo.tipoDeTrabajo.nombre +
			"</td><td>" + item.trabajo.minutos + "</td><td>" + item.trabajo.fecha.substring(0, 10) + "</td></tr>");
	});
}

/**registrar actividad */
function abrirModal(idmodal) {
	var fechaActual = new Date().toISOString().slice(0, 10);

	// Establece la fecha actual como valor predeterminado del campo de entrada de fecha
	$(".form-control.fecha").val(fechaActual);


	let modal = $("#" + idmodal);
	modal.show(500);
}

function cerrarModal() {
	let modal = $(".modal");
	modal.hide();
}


function registrarActividad() {
	let fecha = $("#idfecha").val();
	let actividad = $("#inputSelectActividad").val();
	let tiempo = $("#idtiempo").val();
	let personal = $("#idpersonal").val();

	console.log({ actividad, tiempo, personal, fecha });

	var formulario = {
		fecha: fecha,
		actividad: actividad,
		tiempo: (tiempo * personal)
	};

	let id = $("#idplantacion").text();
	fetch('/rest/plantacion/' + id + '/actividad/registrar', {
		method: 'POST',
		headers: {
			'Content-Type': 'application/json'
		},
		body: JSON.stringify(formulario)
	})
		.then(function (response) {
			//informarResultado(response, "mensaje", "El insumo fue registrado con exito.", "Error al registrar el insumo");
			console.log(response.status);
			if (!response.ok) {
				throw new Error('Error en la respuesta del servidor');
			}
			else {
				cargarDatos();
			}
			return response.text();
		})
		.then(function (texto) {
			//alert(texto);
		})
		.catch(function (error) {
			//alert(error.message);
		});
}

function asociciarActividad() {
	let id = $("#idplantacion").text();
	let idactividad = $("#idactividad").val();

	fetch('/rest/plantacion/' + id + '/actividad/asociar/' + idactividad, {
		method: 'POST',
		headers: {
			'Content-Type': 'application/json'
		},
		body: null
	})
		.then(function (response) {

			if (!response.ok) {
				throw new Error('Error en la respuesta del servidor');
			}
			else {
				cargarDatos();
			}
			return response.text();
		})
		.then(function (texto) {
			//alert(texto);
		})
		.catch(function (error) {
			//alert(error.message);
		});

}


/**validaciones */
function validarTiempo() {
	if ($("#idtiempo").val() == "" || !(Number($("#idtiempo").val()) > 0)) {

		$("#validaciontiempo").show();
		return false;
	}
	else {
		$("#validaciontiempo").hide();
		return true;
	}
}

function validarPersonal() {
	if ($("#idpersonal").val() == "" || !(Number($("#idpersonal").val()) > 0)) {

		$("#validacionpersonal").show();
		return false;
	}
	else {
		$("#validacionpersonal").hide();
		return true;
	}
}

function validarEstandarSelect(idinsumo, idmensaje) {
	let select = document.getElementById(idinsumo);
	if (select.selectedIndex === 0) {

		$("#" + idmensaje).show();
		return false;
	} else {
		$("#" + idmensaje).hide();
		return true;
	}
}

function validarFormulario() {
	if (validarEstandarSelect("inputSelectActividad", "validacionactividad") & validarPersonal() & validarTiempo()) {
		registrarActividad();
	}
}

function cargarTiposDeActividades() {
	$.get("/rest/tipodeactividades", function (data, status) {
		$.each(data, function (i, item) {
			//id-actividad-tiempo-fecha
			$("#inputSelectActividad").append("<option value='" + item.id + "'>" + item.nombre + "</option>");
		});

	});
}

/*gestion de insumos*/
var costos = 0;
function cargarTablaInsumos() {
	let id = $("#idplantacion").text();
	$.get("/rest/plantacioninsumos/plantacion/" + id, function (data, status) {

		$("#tableinsumos tbody").empty();
		console.log(data);
		$.each(data, function (i, item) {
			$("#tableinsumos tbody").append("<tr><td>" + item.insumo.id + "</td><td>" + item.insumo.insumo.nombre +
				"</td><td>" + item.insumo.cantidad + "</td><td>" + item.insumo.fecha.substring(0, 10) + "</td><td>$"
				+ item.insumo.preciounitario + "</td></tr>"
			);
			costos += item.insumo.preciounitario * item.insumo.cantidad
		});

		contador++;
		balance();
	});

}

function cargarTipoDeInsumo() {
	$.get("/rest/tipoinsumos/todos", function (data, status) {

		$.each(data, function (i, item) {
			$("#inputSelectInsumo").append('<option value="' + item.id + '">' + item.nombre + '</option>');
		});
	});
}

function registrarInsumo() {
	if (validarCantidad() & validarEstandarSelect("inputSelectInsumo", "validacion_insumo") & validarPrecio()) {
		let id_insumo = $("#inputSelectInsumo").val();
		let fecha = $("#idfecha").val();
		let cantidad = $("#idcantidad").val();
		let precio = $("#idprecio").val();

		var inventario = {
			id_insumo: id_insumo,
			fecha: fecha,
			cantidad: cantidad,
			precio_unitario: precio
		}

		let id = $("#idplantacion").text();
		fetch('/rest/plantacion/' + id + '/insumo/registrar', {
			method: 'POST',
			headers: {
				'Content-Type': 'application/json'
			},
			body: JSON.stringify(inventario)
		})
			.then(function (response) {
				//informarResultado(response, "mensaje", "El insumo fue registrado con exito.", "Error al registrar el insumo");

				if (!response.ok) {
					throw new Error('Error en la respuesta del servidor');
				}
				else {
					cargarTablaInsumos();
				}
				return response.text();
			})
			.then(function (texto) {
				//alert(texto);
			})
			.catch(function (error) {
				//alert(error.message);
			});
	}
}

function asociciarInsumo() {
	let id = $("#idplantacion").text();
	let idinsumo = $("#idinsumo").val();

	fetch('/rest/plantacion/' + id + '/insumo/asociar/' + idinsumo, {
		method: 'POST',
		headers: {
			'Content-Type': 'application/json'
		},
		body: null
	})
		.then(function (response) {

			if (!response.ok) {
				throw new Error('Error en la respuesta del servidor');
			}
			else {
				cargarTablaInsumos();
			}
			return response.text();
		})
		.then(function (texto) {
			//alert(texto);
		})
		.catch(function (error) {
			//alert(error.message);
		});
}

function validarCantidad() {
	if ($("#idcantidad").val() == "" || !(Number($("#idcantidad").val()) > 0)) {

		$("#validacion_cantidad").show();
		return false;
	}
	else {
		$("#validacion_cantidad").hide();
		return true;
	}
}

function validarPrecio() {
	if ($("#idprecio").val() == "" || !(Number($("#idprecio").val()) > 0)) {

		$("#validacion_precio").show();
		return false;
	}
	else {
		$("#validacion_precio").hide();
		return true;
	}
}

/*gestion de pedidos*/

function cargarProductos() {
	let id = $("#idplantacion").text();

	$.get("/rest/plantacion/" + id + "/productos", function (data, status) {

		$.each(data, function (i, item) {
			$("#tableproductos tbody").append("<tr><td>" + item[0] + "</td><td>" + item[1] + "</td><td>$" + item[2] + "</td></tr>");

		});


	});
}

/*graficos*/
function balance() {
	if (contador == 3) {
		const titulo = 'Balance';
		const text = 'Balance / Plantacion';

		let data = [{ "label": "Ingreso", "valor": ingresos }, { "label": "Costos", "valor": costos }];
		console.log(data);
		graficar(data, 'myChart', titulo, text);
	}
}

function cargarGraficoDePlantacion() {
	let id = $("#idplantacion").text();


	const text = 'Productos / Cantidad';

	$.get("/rest/plantacion/produccion?id=" + id, function (data, status) {
		graficarLine(data, 'myChartProduccion', 'Produccion - Meses', text);

	});

	$.get("/rest/plantacion/ingresos?id=" + id, function (data, status) {
		graficarLine(data, 'myChartIngresos', 'Ingresos - Meses', text);

	});

	$.get("/rest/plantacion/precios?id=" + id, function (data, status) {
		graficarLine(data, 'myChartPrecios', 'Precios - Meses', text);

	});

	$.get("/rest/plantacioninsumos/plantacion/" + id + "/datos", function (data, status) {
		graficar(data, 'myChartInsumos', 'Precios - Insumo', text);
	});

	$.get("/rest/plantacion/" + id + "/actividad/grafico", function (data, status) {
		graficar(data, 'myChartActividad', 'Tiempo - Actividad', text);
	});
}