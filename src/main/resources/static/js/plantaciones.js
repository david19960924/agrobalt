/**
 * 
 */

let plantaciones = new Map();
//plantaciones en estado plantines
function cargarDatos() {
	$.get("/rest/plantaciones/plantado", function(data, status) {

		$("#table tbody").empty();

		$.each(data, function(i, item) {

			plantaciones.set(item.id, item);

			$("#table tbody").append("<tr><td>" + item.id + "</td><td>" + item.cultivo.nombre +
			"</td><td>" + item.surcos + "</td><td>" + obtenerFechaSimple(item.fechaplantacion) + "</td><td>" +
			item.cuadro + "</td><td><button class='btn btn-primary btn-sm' onclick='plantacioGestion("+ item.id +
			")'><i class='bi bi-eye'></i>Ver</button><button onclick='editarPlantacion("+item.id+
            ")' class='btn btn-secondary btn-sm'><i class='bi bi-pencil'></i>Editar</button>"+
            "<button onclick='eliminarPlantacion("+item.id+
            ")' class='btn btn-danger btn-sm'><i class='bi bi-trash'></i>Eliminar</button></td></tr>");
		});
	});
}

function cargarPlantacionesEnProduccion(){
    $.get("/rest/plantaciones/produciendo", function(data, status) {

            $("#tableproduccion tbody").empty();

    		$.each(data, function(i, item) {

                plantaciones.set(item.id, item);

    			$("#tableproduccion tbody").append("<tr><td>" + item.id + "</td><td>" + item.cultivo.nombre +
    			"</td><td>" + item.surcos + "</td><td>" + obtenerFechaSimple(item.fechaplantacion) + "</td><td>" +
    			item.cuadro + "</td><td>"+"<button class='btn btn-primary btn-sm' onclick='plantacioGestion("+ item.id +")'><i class='bi bi-eye'></i>Ver</button>"+
    			"<button onclick='editarPlantacion("+item.id+")' class='btn btn-secondary btn-sm'><i class='bi bi-pencil'></i>Editar</button>" +
    			"<button onclick='eliminarPlantacion("+item.id+")' class='btn btn-danger btn-sm'><i class='bi bi-trash'></i>Eliminar</button></td></tr>");

    		});
    	});
}


var plantacion;

function editarPlantacion(idplantacion){
	plantacion = plantaciones.get(idplantacion);
	//plantacion = plantaciones[idplantacion];
	
	$("#idfechaEditar").val(plantacion.fechaplantacion.substring(0, 10));
	
	$("#idplantaEditar").val(plantacion.cultivo.nombre);
	
	$("#idcanterosEditar").val(plantacion.surcos);
	
	$("#idcuadroEditar").val("Zona " + plantacion.cuadro);
	
	$("#inputSelectEstado").val(plantacion.estado);
	
	let modal = $("#modaleditar");
	modal.show(500);
}

/*Actualizar plantacion*/
function guardarPlantacion(){
	let canteros = $("#idcanterosEditar").val();
	let estado = $("#inputSelectEstado").val();
	
	var datos = {
		id : plantacion.id,
		canteros : canteros,
		estado : estado
	};
	
	fetch('/rest/plantaciones/actualizar', {
		method: 'PUT',
		headers: {
			'Content-Type': 'application/json'
		},
		body: JSON.stringify(datos)
	})
		.then(function(response) {
			//informarResultado(response);

			if (!response.ok) {
				throw new Error('Error en la respuesta del servidor');
			}
			else {
			    plantaciones.clear();
				cargarDatos();
				cargarPlantacionesEnProduccion();
			}
			return response.text();
		})
		.then(function(texto) {
			//alert(texto);
		})
		.catch(function(error) {
			//alert(error.message);
		});
}

function obtenerFechaSimple(fecha) {
	let fechaSimple = '';
	if (fecha != null) {
		fechaSimple = fecha.substring(0, 10);
	}
	return fechaSimple;
}

function abrirModal() {
	var fechaActual = new Date().toISOString().slice(0, 10);

	// Establece la fecha actual como valor predeterminado del campo de entrada de fecha
	document.getElementById("idfecha").value = fechaActual;

	let modal = $("#modalregistrar");
	modal.show(500);
}

function cerrarModal() {
	let modal = $(".modal");
	modal.hide();
}

/**registrar planta */
function guardarPlanta(){
	let nombre = $("#idplanta").val();
	var planta = {
		nombre: nombre
	};
	
	fetch('/rest/planta/registrar', {
			method: 'POST',
			headers: {
				'Content-Type': 'application/json'
			},
			body: JSON.stringify(planta)
		})
			.then(function(response) {
				//informarResultado(response);

				if (!response.ok) {
					throw new Error('Error en la respuesta del servidor');
				}
				else {
					//cargarDatos();
				}
				return response.text();
			})
			.then(function(texto) {
				//alert(texto);
			})
			.catch(function(error) {
				//alert(error.message);
			});
}

function abrirModalPlanta(){
	let modal = $("#modalplanta");
	modal.show(500);
}

/**registrar plantacion */
function registrarPlantacion() {
	if (validarCanteros() & validarPlanta() & validarZona()) {
		let idplanta = $("#inputSelectPlanta").val();
		let canteros = $("#idcanteros").val();
		let cuadro = $("#inputSelectCuadro").val();
		let fecha = $("#idfecha").val();

		var plantacion = {
			idplanta: idplanta,
			canteros: canteros,
			cuadro: cuadro,
			fecha: fecha
		}

		fetch('/rest/plantaciones/insertar', {
			method: 'POST',
			headers: {
				'Content-Type': 'application/json'
			},
			body: JSON.stringify(plantacion)
		})
			.then(function(response) {
				informarResultado(response);

				if (!response.ok) {
					throw new Error('Error en la respuesta del servidor');
				}
				else {
					 plantaciones.clear();
                     cargarDatos();
                     cargarPlantacionesEnProduccion();
				}
				return response.text();
			})
			.then(function(texto) {
				//alert(texto);
			})
			.catch(function(error) {
				//alert(error.message);
			});
	}
}

function cargarDatosModal() {
	$.get("/rest/plantas", function(data, status) {

		$.each(data, function(i, item) {

			$("#inputSelectPlanta").append("<option value='" + item.id + "'>" + item.nombre + "</option>");
		});
	});
}

function informarResultado(response) {

	var informador = $("#mensaje");

	if (response.ok) {
		informador.append('<div class="alert alert-success" role="alert">La plantacion fue registrada con exito</div>');

	} else {
		informador.append('<div class="alert alert-warning" role="alert">Hubo un error al registrar la plantacion</div>');
	}

	setTimeout(function() {
		informador.empty();
	}, 5000);
}

function validarCanteros() {
	if ($("#idcanteros").val() == "" || !(Number($("#idcanteros").val()) > 0)) {

		$("#validacion_canteros").show();
		return false;
	}
	else {
		$("#validacion_canteros").hide();
		return true;
	}
}

function validarPlanta() {
	let select = document.getElementById("inputSelectPlanta");
	if (select.selectedIndex === 0) {

		$("#validacion_planta").show();
		return false;
	} else {
		$("#validacion_planta").hide();
		return true;
	}
}


function validarZona() {
	let select = document.getElementById("inputSelectCuadro");
	if (select.selectedIndex === 0) {

		$("#validacion_zona").show();
		return false;
	} else {
		$("#validacion_zona").hide();
		return true;
	}
}

function cargarGrafico() {
	const titulo = 'Plantaciones';
	const text = 'Canteros - Plantaciones';


	$.get("/rest/plantaciones/estadisticas", function(data, status) {
		graficar(data, 'myChart', titulo, text)

	});
}

function eliminarPlantacion(idPlantacion){
      if (confirm("Eliminar plantacion") == true) {

          fetch('/rest/plantaciones/' + idPlantacion +'/eliminar', {
               method: 'DELETE',})
          .then(function(response) {
               if (!response.ok) {
                    throw new Error('Error en la respuesta del servidor');
               }else{
                    plantaciones.clear();
                    cargarDatos();
                    cargarPlantacionesEnProduccion();
               }

               return response.text();
          })
          .then(function(texto) {}).catch(function(error) {});
      }
}

/**gestion de plantaciones */
function plantacioGestion(id){
	location.href = "/agrobalt/plantaciongestion/" + id;
}




