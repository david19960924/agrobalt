/**
 * 
 */
 /**grafico dinamico */
var grafico;
var gastos;

var indicador; 
var boton_siguiente;
var boton_anterior; 
let index; 
let sizeEsperado = 15;

let diccionarioInsumos = new Map();
let diccionarioPlantaciones = new Map();

function establecerDatosIniciales(){
    let año_actual =  new Date().getFullYear();
    for(;año_actual > 2020;año_actual--){
        $("#select-year").append('<option value="' + año_actual + '">' + año_actual + '</option>');
    }

    $.get("/rest/insumos/gastos", function(data, status) {
        gastos.graficar(data);
    });
}


/**carga de datdos */
function cargarDatos() {
	index = 1;
	$.get("/rest/insumos/listar?maxresults=15&posicion=" + index, function(data, status) {
		actualizarNavegador(data.length, index, sizeEsperado, indicador, boton_siguiente, boton_anterior);
		cargarTablaInsumos(data);
	});

}

function anterior() {
	index--;
	$.get("/rest/insumos/listar?maxresults=15&posicion=" + index, function(data, status) {
		actualizarNavegador(data.length, index, sizeEsperado, indicador, boton_siguiente, boton_anterior);
		cargarTablaInsumos(data);
	});
}

function siguiente() {
	index++;
	$.get("/rest/insumos/listar?maxresults=15&posicion=" + index, function(data, status) {
		actualizarNavegador(data.length, index, sizeEsperado, indicador, boton_siguiente, boton_anterior);
		cargarTablaInsumos(data);
	});
}

function cargarTablaInsumos(data) {//data json
	diccionarioInsumos.clear();
	$("#table tbody").empty();
	$.each(data, function(i, item) {
	    diccionarioInsumos.set(item.id, item);

		$("#table tbody").append("<tr><td>" + item.id + "</td><td>" + item.insumo.nombre +
			"</td><td>" + item.cantidad + "</td><td>" + item.fecha.substring(0, 10) + "</td><td>$"
			+ item.preciounitario + "<td> " + (item.cantidad * item.preciounitario) +
			" </td><td><button class='btn btn-secondary btn-sm' onclick='editarInsumo("+ item.id +
			")'><i class='bi bi-pencil'></i>Editar</button><button onclick='eliminarInsumo(" + item.id + ")' " +
			"class='btn btn-danger btn-sm'><i class='bi bi-trash'></i>Eliminar</button></td></tr>");
	});
}

/**registrar insumo */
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

function cargarTipoDeInsumo() {
	$.get("/rest/tipoinsumo/todos", function(data, status) {

		$.each(data, function(i, item) {
			$("#inputSelectInsumo").append('<option value="' + item.id + '">' + item.nombre + '</option>');
		});
	});
}

function cargarPlantacionesActivas(){
    $.get("/rest/plantaciones", function(data, status) {
    		$.each(data, function(i, item) {
    			let stroption = "<option value='" + item.id +"'>" + item.cultivo.nombre +"</option>";

    			$("#inputSelectPlantacion").append(stroption);
    		});

    });
}

function registrarInsumo() {
	if (validarCantidad() & validarEstandarSelect("inputSelectInsumo", "validacion_insumo") & validarPrecio()) {
		let id_insumo = $("#inputSelectInsumo").val();
		let fecha = $("#idfecha").val();
		let cantidad = $("#idcantidad").val();
		let precio = $("#idprecio").val();
        let idplantacion = $("#inputSelectPlantacion").val();

		var inventario = {
			id_insumo: id_insumo,
			fecha: fecha,
			cantidad: cantidad,
			precio_unitario: precio,
			idplantacion: idplantacion
		}

        let path;
        if(idplantacion == 0){
            path = '/rest/insumos/registrar';
        }
        if(idplantacion > 0){
            path = '/rest/plantacioninsumos/registrar';
        }

		fetch(path, {
			method: 'POST',
			headers: {
				'Content-Type': 'application/json'
			},
			body: JSON.stringify(inventario)
		})
			.then(function(response) {
				informarResultado(response, "mensaje", "El insumo fue registrado con exito.", "Error al registrar el insumo");

				if (!response.ok) {
					throw new Error('Error en la respuesta del servidor');
				}
				else {
					cargarDatos();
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

function editarInsumo(idInsumo){
     let insumo = diccionarioInsumos.get(idInsumo);
     console.log(insumo);

     $("#idInsumoEditar").val(insumo.id + " " + insumo.insumo.nombre);
     $("#idFechaEditar").val( new Date(insumo.fecha).toISOString().slice(0, 10));
     $("#idCantidadEditar").val(insumo.cantidad);
     $("#idPrecioEditar").val(insumo.preciounitario);

    let modal = $("#modalEditar");
	modal.show(500);
}

function guardarEdicion(){
    let inputInsumo = $("#idInsumoEditar").val();
    let idInsumo = parseInt(inputInsumo.split(" ")[0]);
    let idTipoInsumo = diccionarioInsumos.get(idInsumo).insumo.id ;
    let fecha = $("#idFechaEditar").val();
    let cantidad = $("#idCantidadEditar").val();
    let precio = $("#idPrecioEditar").val();

    var insumo = {
                id: idInsumo,
    			id_insumo: idTipoInsumo,
    			fecha: fecha,
    			cantidad: cantidad,
    			precio_unitario: precio
    		}

    console.log(insumo);

    fetch('/rest/insumos/actualizar', {
    			method: 'PUT',
    			headers: {
    				'Content-Type': 'application/json'
    			},
    			body: JSON.stringify(insumo)
    		})
    			.then(function(response) {
    				informarResultado(response, "mensaje", "El insumo fue registrado con exito.", "Error al registrar el insumo");

    				if (!response.ok) {
    					throw new Error('Error en la respuesta del servidor');
    				}
    				else {
    					cargarDatos();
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


function informarResultado(response, idContentResult, okMensaje, errorMensaje) {
	var informador = $("#" + idContentResult);

	if (response.ok) {
		informador.append('<div class="alert alert-success" role="alert">' + okMensaje + '</div>');

	} else {
		informador.append('<div class="alert alert-warning" role="alert">' + errorMensaje + '</div>');
	}

	setTimeout(function() {
		informador.empty();
	}, 5000);
}



function validarEstandarSelect(idinsumo, idmensaje){
	let select = document.getElementById(idinsumo);
	if (select.selectedIndex === 0) {

		$("#" + idmensaje).show();
		return false;
	} else {
		$("#" + idmensaje).hide();
		return true;
	}
}

function validarNombre(){
	if($("#idnombre_i").val() == ""){
		$("#validacion_nombre_i").show();
		return false;
	}else{
		$("#validacion_nombre_i").hide();
		return true;
	}
}


function eliminarInsumo(id){
    if (confirm("Eliminar insumo") == true) {

               fetch('/rest/insumos/eliminar/' + id, {
                        method: 'DELETE',
                      })
                      .then(function(response) {
                                  				if (!response.ok) {
                                  					throw new Error('Error en la respuesta del servidor');
                                  				}
                                  				window.location.reload();
                                  				return response.text();
                                  			})
                                  			.then(function(texto) {

                                  			})
                                  			.catch(function(error) {

                                  			});
            }
}



function cargarGrafico(año) {

	$.get("/rest/insumos/costosporinsumoaño?año=" + año, function(data, status) {
		/*crear lista inventario*/
		let items_insumos = [];
        $.each(data, function(i, item) {

                        item[0] += "(" + item[1] + ")";
                    	items_insumos.push({
                            datoX : item[0],
                            datoY : item[2]
                        });
        });

        grafico.graficar(items_insumos);

	});
}
