/**
 * 
 */

function cargarDatos() {
	obtenerFechaSimple();

	let idventa = $("#idventa").text();

	$("#table tbody").empty();

	$.get("/rest/ventas/pedidos/" + idventa, function(data, status) {
        let precio;
		$.each(data, function(i, item) {
		    precio = "";
		    if(item.precio != null){
		        precio = item.precio.toString();
		    }

			$("#table tbody").append("<tr id='tr" + item.id + "'><td>" + item.id + "</td><td>" + item.producto.nombre + "</td><td><span id='idcantidad" + item.id + "'>" +
				item.cantidad + "</span></td><td><div class='input-group'><span>$</span><span id='idprecio" + item.id + "'>" + precio + "</span></div></td><td>$" + (item.cantidad * item.precio) +
				"</td><td id='td" + item.id + "'><button onclick='editarPedido(" + item.id + ")' class='btn btn-secondary btn-sm'>Editar</button>" +
				"<button onclick='eliminarPedido(" + item.id + ")' class='btn btn-danger btn-sm'>Eliminar</button></td></tr>");

		});

	});
}

var fila_editable;
let contenido_inicial;

function editarPedido(idpedido) {

	//copiar el contenido inicial
	fila_editable = $("#tr" + idpedido);
	contenido_inicial = fila_editable.children().clone();

	//crear inputs
	let cantidad = $("#idcantidad" + idpedido).text();
	let precio = $("#idprecio" + idpedido).text();


	// Seleccionar el span que se quiere vaciar
	$("#idprecio" + idpedido).empty();
	$("#idcantidad" + idpedido).empty();

	$("#idprecio" + idpedido).append('<input type="text" id="input_precio' + idpedido + '" class="form-control" value="' + precio + '">');
	$("#idcantidad" + idpedido).append('<input type="text" id="input_cantidad' + idpedido + '" class="form-control" value="' + cantidad + '">');

	//crear botones de edicion
	$("#td" + idpedido).empty();
	$("#td" + idpedido).append("<button onclick='actualizarPedido(" + idpedido + ")' class='btn btn-success btn-sm'>Guardar</button>");
	$("#td" + idpedido).append("<button onclick='cancelarEdicion()' class='btn btn-danger btn-sm'>Cancelar</button>");

	desabilitarBotonesEditar();
}



function cancelarEdicion() {
	fila_editable.html(contenido_inicial);

	$(".btn-secondary").attr("disabled", false);
}


function desabilitarBotonesEditar() {
	$(".btn-secondary").attr("disabled", true);
}

function actualizarPedido(idpedido) {

	//obtengo los datos
	let precio = $("#input_precio" + idpedido).val();
	let cantidad = $("#input_cantidad" + idpedido).val();

	console.log("cantidad:" + cantidad + " precio:" + precio);
	//guardo los datos a actualizar
	var datos = {
		id: idpedido,
		cantidad: cantidad,
		precio: precio
	};

	//envio los datos
	fetch('/rest/pedido/' + idpedido + '/actualizar', {
		method: 'PUT',
		headers: {
			'Content-Type': 'application/json'
		},
		body: JSON.stringify(datos)
	})
		.then(function(response) {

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

function informarResultado(response) {
	var informador = $("#idmensaje");

	if (response.ok) {
		informador.append('<div class="alert alert-success" role="alert">El pago fue registrado con exito</div>');
		
	} else {
		informador.append('<div class="alert alert-warning" role="alert">Hubo un error al registrar el pago</div>');
	}
	
	setTimeout(function() {
			informador.empty();
		}, 5000);
}


/**funciones utiles */

/*function obtenerFechaSimple() {
	let fechaSimple = $("#fecha").text();

	fechaSimple = fechaSimple.substring(0, 10);

	$("#fecha").text(fechaSimple);
}*/
function obtenerFechaSimple() {
    let fechaTexto = $("#fecha").text().substring(0, 10); // YYYY-MM-DD

    const dias = [
        "Domingo",
        "Lunes",
        "Martes",
        "Miércoles",
        "Jueves",
        "Viernes",
        "Sábado"
    ];

    const fecha = new Date(fechaTexto + "T00:00:00"); // evita problemas de zona horaria
    const nombreDia = dias[fecha.getDay()];

    $("#fecha").text(nombreDia + " " + fechaTexto);
}

function goBack() {
	window.location = "/agrobalt/ventas";
}

//carga de pedidos nuevos
var productos = {};

function cargarProductos() {
	$.get("/rest/productos", function(data, status) {

		$.each(data, function(i, item) {
			productos[item.id] = item;
			$("#inputSelectProducto").append('<option value="' + item.id + '">' + item.nombre + '</option>');
		});
	});
}

function cargarPlantacionesPorProducto() {
	$("#inputSelectPlantacion").empty();
	let idproducto = $("#inputSelectProducto").val();
	$.get("/rest/plantaciones/producto/" + productos[idproducto].tipocultivo, function(data, status) {

		$.each(data, function(i, item) {
			$("#inputSelectPlantacion").append('<option value="' + item.id + '">' + item.cultivo.nombre + ' ' + item.id + '</option>');
		});
	});
}

function agregarPedido() {
        let idventa = $("#idventa").text();
		let id_plantacion = $("#inputSelectPlantacion").val();
		let id_producto = $("#inputSelectProducto").val();
		let cantidad = $("#idcantidad").val();

		var pedido = {
           			id_venta: idventa,
           			id_producto: id_producto,
           			id_plantacion: id_plantacion,
           			cantidad: cantidad
           		}

           		console.log(pedido);

           		fetch('/rest/pedido/nuevo', {
           			method: 'POST',
           			headers: {
           				'Content-Type': 'application/json'
           			},
           			body: JSON.stringify(pedido)
           		}).then(function(response) {
           				if (!response.ok) {
           					throw new Error('Error en la respuesta del servidor');
           				}
           				cargarDatos();
           				return response.text();
           			})
           			.then(function(texto) {

           			})
           			.catch(function(error) {

           			});


}

function eliminarPedido(id){
    fetch('/rest/pedido/' + id +'/eliminar', {
      method: 'DELETE',
    })
    .then(function(response) {
                				if (!response.ok) {
                					throw new Error('Error en la respuesta del servidor');
                				}
                				cargarDatos();
                				return response.text();
                			})
                			.then(function(texto) {

                			})
                			.catch(function(error) {

                			});
}

function setEstado(){
    let select = document.getElementById("venta_estado");
    if (!(select.selectedIndex === 0)){
        let idventa = $("#idventa").text();
        let estado = $("#venta_estado").val();

        fetch('/rest/venta/' + idventa + '?estado=' + estado, {
               			method: 'PUT',

               		}).then(function(response) {

               				if (!response.ok) {
               					throw new Error('Error en la respuesta del servidor');
               				}
               				return response.text();
               			})
               			.then(function(texto) {
               				 location.reload();
               			})
               			.catch(function(error) {
               				//alert(error.message);
               			});
    }
}

function cancelarVenta(){

    if (confirm("Cancelar venta") == true) {
       let idventa = $("#idventa").text();

       fetch('/rest/venta/' + idventa +'/eliminar', {
                method: 'DELETE',
              })
              .then(function(response) {
                          				if (!response.ok) {
                          					throw new Error('Error en la respuesta del servidor');
                          				}
                          				window.location.href = '/agrobalt/ventas';
                          				return response.text();
                          			})
                          			.then(function(texto) {

                          			})
                          			.catch(function(error) {

                          			});
    }
}

/*
function validarCliente() {
	let select = document.getElementById("inputSelectCliente");
	if (select.selectedIndex === 0) {
		$("#validacion_cliente").show();
		return false;
	} else {
		$("#validacion_cliente").hide();
		return true;
	}
}

function validarProducto() {
	let select = document.getElementById("inputSelectProducto");
	if (select.selectedIndex === 0) {
		console.log("No se ha seleccionado ningún producto.");
		$("#validacion_producto").show();
		return false;
	} else {
		$("#validacion_producto").hide();
		return true;
	}
}

function validarPlantacion() {
	let select = document.getElementById("inputSelectPlantacion");
	if (select.selectedIndex === 0) {
		console.log("No se ha seleccionado ningún plantacion.");
		return false;
	} else {
		console.log("Se ha seleccionado la plantacion " + select.value + ".");
		return true;
	}
	return true;
}

function validarCantidad() {
	if ($("#idcantidad").val() == "" || !(Number($("#idcantidad").val()) > 0)) {
		console.log("no se ha ingresado ninguna cantidad o la cantidad no es correcta");
		$("#validacion_cantidad").show();
		return false;
	}
	else {
		$("#validacion_cantidad").hide();
		return true;
	}
}
*/