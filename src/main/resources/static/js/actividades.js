/**
 * 
 */
var indicador;
var boton_siguiente;
var boton_anterior;
let index;
let sizeEsperado = 15;

function establecerDatosIniciales() {
	let año_actual = new Date().getFullYear();
	for (; año_actual > 2020; año_actual--) {
		$("#select-year").append('<option value="' + año_actual + '">' + año_actual + '</option>');
	}
}

function cargarDatos() {
	index = 1;
	$.get("/rest/actividades?maxresults=15&posicion=" + index, function (data, status) {
		actualizarNavegador(data.length, index, sizeEsperado, indicador, boton_siguiente, boton_anterior);
		cargarTablaActividades(data);
	});

}

function anterior() {
	index--;
	$.get("/rest/actividades?maxresults=15&posicion=" + index, function (data, status) {
		actualizarNavegador(data.length, index, sizeEsperado, indicador, boton_siguiente, boton_anterior);
		cargarTablaActividades(data);
	});
}

function siguiente() {
	index++;
	$.get("/rest/actividades?maxresults=15&posicion=" + index, function (data, status) {
		actualizarNavegador(data.length, index, sizeEsperado, indicador, boton_siguiente, boton_anterior);
		cargarTablaActividades(data);
	});
}

function cargarTablaActividades(data) {
	$("#table tbody").empty();

	$.each(data, function (i, item) {

		$("#table tbody").append("<tr><td>" + item.id + "</td><td>" + item.tipoDeTrabajo.nombre +
			"</td><td>" + (item.minutos / 60) + "</td><td>" + item.fecha.substring(0, 10) + "</td>" +
			"<td>" + item.empleado.nombre + "</td><td> " + item.pagohora + "</td>" +
			"<td><button class='btn btn-secondary btn-sm' onclick='cargarModalActualizarActividad(" + item.id +
			 ")'><i class='bi bi-pencil'></i>Editar</button>" +"<button onclick='eliminarActividad(" + item.id +
			")' class='btn btn-danger btn-sm'><i class='bi bi-trash'></i>Eliminar</button></td></tr>");
	});
}

var myChart;

function cargarGrafico(año) {
	if (myChart != undefined) {
		myChart.destroy();
		console.log('destruyendo chart');
	}

	const titulo = 'Tiempo-Actividad';
	const text = 'Costos / Insumos';

	$.get("/rest/actividades/datos/" + año, function (data, status) {
		myChart = graficar(data, 'chartActividades', titulo, text);

	});
}

function cargarGraficoSemana() {
	var fecha = new Date();
	var año = fecha.getFullYear();

	const titulo = 'Tiempo-Semana';
	const text = 'Costos / Insumos';

	$.get("/rest/actividades/semana?año=" + año, function (data, status) {
		graficar(data, 'chartSemanas', titulo, text);

	});
}

/**registrar actividad */
function abrirModal() {
	var fechaActual = new Date().toISOString().slice(0, 10);

	// Establece la fecha actual como valor predeterminado del campo de entrada de fecha
	document.getElementById("idfecha").value = fechaActual;

	let modal = $("#modalregistrar");
	modal.show(500);
}

function abrirModalActividadLocal(){

    var fechaActual = new Date().toISOString().slice(0, 10);
    document.getElementById("idfechalocal").value = fechaActual;

    let modal = $("#modalregistrarlocal");
    modal.show(500);
}

function cerrarModal() {
	let modal = $(".modal");
	modal.hide();
}

function cargarTiposDeActividades() {
	$.get("/rest/tipodeactividades", function (data, status) {
		$.each(data, function (i, item) {
			//id-actividad-tiempo-fecha
			$("#inputSelectActividad").append("<option value='" + item.id + "'>" + item.nombre + "</option>");
			$("#inputSelectActividadlocal").append("<option value='" + item.id + "'>" + item.nombre + "</option>");
		});

	});
}

function cargarPlantacionesActivas() {
	$.get("/rest/plantaciones", function (data, status) {
		$.each(data, function (i, item) {
			//id-actividad-tiempo-fecha
			$("#inputSelectPlantacion").append("<option value='" + item.id + "'>" + item.cultivo.nombre + "</option>");
			$("#inputSelectPlantacionlocal").append("<option value='" + item.id + "'>" + item.cultivo.nombre + "</option>");
		});

	});
}

function cargarSelectEmpleados(){
    $.get("/rest/empleados/todos", function (data, status) {
    		$.each(data, function (i, item) {
    			$("#inputSelectTrabajador").append("<option value='" + item.id + "'>" + item.nombre + "</option>");
    		});

    	});
}

function registrarActividad() {
	let fecha = $("#idfecha").val();
	let actividad = $("#inputSelectActividad").val();
	let personal = $("#idpersonal").val();
	let idplantacion = $("#inputSelectPlantacion").val();
    let idtrabajador = $("#inputSelectTrabajador").val();
    let pagohora = $("#idpagohora").val();

    let tiempo = $("#idtiempo").val();;
    let strtiempo = $("#btn_tiempo").text();

    if(strtiempo == "Horas"){
        tiempo = tiempo * 60;
    }

	console.log({ actividad, tiempo, personal, fecha, idplantacion, idtrabajador, pagohora });

	var formulario = {
		fecha: fecha,
		actividad: actividad,
		tiempo: (tiempo * personal),
		idplantacion: idplantacion,
		idtrabajador: idtrabajador,
		pagohora: pagohora
	};

	fetch('/rest/actividades/registrar', {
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

function registrarActividadLocal() {
	let fecha = $("#idfechalocal").val();
	let actividad = $("#inputSelectActividadlocal").val();
	let personal = $("#idpersonallocal").val();
	let idplantacion = $("#inputSelectPlantacionlocal").val();

	let tiempo = $("#idtiempolocal").val();;
    let strtiempo = $("#btn_tiempolocal").text();

    if(strtiempo == "Horas"){
        tiempo = tiempo * 60;
    }

	var formulario = {
		fecha: fecha,
		actividad: actividad,
		tiempo: (tiempo * personal),
		idplantacion: idplantacion
	};

    console.log({ actividad, tiempo, personal, fecha, idplantacion});
    console.log(formulario);


	fetch('/rest/actividades/registrarlocal', {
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

/**validaciones */
function validarTiempo(idTiempo) {
	if ($("#" + idTiempo).val() == "" || !(Number($("#" + idTiempo).val()) > 0)) {

		$("#validaciontiempo").show();
		return false;
	}
	else {
		$("#validaciontiempo").hide();
		return true;
	}
}

function validarPersonal(idPersonal) {
	if ($("#" + idPersonal).val() == "" || !(Number($("#" + idPersonal).val()) > 0)) {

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
	if (validarEstandarSelect("inputSelectActividad", "validacionactividad") & validarPersonal("idpersonal")
	& validarTiempo("idtiempo")) {

		registrarActividad();
	}
}

function validarFormularioLocal(){
    if (validarEstandarSelect("inputSelectActividadlocal", "validacionactividadlocal") & validarPersonal("idpersonallocal")
    	& validarTiempo("idtiempolocal")) {

    		registrarActividadLocal();
    }

}

/*crear actividad*/
function crearActividad() {
	let nombre = $("#idnombre_a").val();

	if (nombre == "") {
		alert("Debe ingresar el nombre del actividad");
		return;
	} else {
		let formulario = {
			nombre: nombre
		};

		fetch('/rest/actividades/crear', {
			method: 'POST',
			headers: {
				'Content-Type': 'application/json'
			},
			body: JSON.stringify(formulario)
		}).then(function (response) {
			if (response.ok) {
				console.log("Exicto al registrar la actividad");
				cargarTiposDeActividades();
			}
			return response.text();
		})
			.then(function (texto) {

			})
			.catch(function (error) {

			});
	}
}

function seleccionarTiempo(t) {
	if (t == 1) {
		$("#btn_tiempo").text("Minutos");
	}
	if (t == 2) {
		$("#btn_tiempo").text("Horas");
	}
}

function seleccionarTiempoLocal(medicion) {
         	if (medicion == 1) {
         		$("#btn_tiempolocal").text("Minutos");
         	}
         	if (medicion == 2) {
         		$("#btn_tiempolocal").text("Horas");
         	}
}

function eliminarActividad(id) {
	if (confirm("Eliminar actividad") == true) {

		fetch('/rest/actividad/' + id + '/eliminar', {
			method: 'DELETE',
		})
			.then(function (response) {
				if (!response.ok) {
					throw new Error('Error en la respuesta del servidor');
				}
				window.location.reload();
				return response.text();
			})
			.then(function (texto) {

			})
			.catch(function (error) {

			});
	}
}


function cargarModalActualizarActividad(idActividad){
    let modal = $("#modalactualizar");
    modal.show(500);

    $.get("/rest/actividad/" + idActividad, function (data, status) {
    		 $("#idActividad").text(data.id);
    		 $("#idfechactualizar").val(data.fecha.substring(0,10));
    		 $("#trabajo").val(data.tipoDeTrabajo.nombre);
    		 $("#tiempoActualizar").val((data.minutos / 60));
    		 $("#salario").val(data.pagohora);
             $("#trabajador").val(data.empleado.nombre);
    });

}

function actualizarActividad() {

    let idActividad =  $("#idActividad").text();
    let pagohora = $("#salario").val();
    let tiempo = $("#tiempoActualizar").val();;
    let strtiempo = $("#btn_tiempo_actualizar").text();

    if(strtiempo == "Horas"){
       tiempo = tiempo * 60;
    }

	console.log({ idActividad, tiempo, pagohora });

	var formulario = {
		id: idActividad,
		tiempo: tiempo,
		pagohora: pagohora
	};

	fetch('/rest/actividades/actualizar', {
		method: 'PUT',
		headers: {
			'Content-Type': 'application/json'
		},
		body: JSON.stringify(formulario)
	})
		.then(function (response) {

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

		})
		.catch(function (error) {

		});
}