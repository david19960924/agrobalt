/**
 * 
 */

var url_fuente;
const ventas = new Map();
var indicador;
var boton_siguiente;
var boton_anterior;
let index;
let sizeEsperado = 15;

function cargarDatos() {
	index = 1;
	url_fuente = "/rest/ventas/pagina";

	$.get(url_fuente + "?maxresults=15&posicion=" + index, function (data, status) {
		actualizarNavegador(data.length, index, sizeEsperado, indicador, boton_siguiente, boton_anterior);
		cargarTablaVentas(data);
	});


}


function cargarVentasPorCliente(idcliente) {
	index = 1;
	url_fuente = "/rest/ventas/" + idcliente;

	$.get(url_fuente + "?maxresults=15&posicion=" + index, function (data, status) {
		actualizarNavegador(data.length, index, sizeEsperado, indicador, boton_siguiente, boton_anterior);
		cargarTablaVentas(data);
	});

}

function paginacion_siguiente() {
	index++;
	$.get(url_fuente + "?maxresults=15&posicion=" + index, function (data, status) {
		actualizarNavegador(data.length, index, sizeEsperado, indicador, boton_siguiente, boton_anterior);
		cargarTablaVentas(data);
	});


}

function paginacion_anterior() {
	index--;
	$.get(url_fuente + "?maxresults=15&posicion=" + index, function (data, status) {
		actualizarNavegador(data.length, index, sizeEsperado, indicador, boton_siguiente, boton_anterior);
		cargarTablaVentas(data);
	});

}


function cargarTablaVentas(datajson) {

	$("#table tbody").empty();

	let estado = ["<span class='badge bg-warning text-dark'>Pendiente</span>",
	"<span class='badge bg-success'>Cobrado</span>"]

	$.each(datajson, function (i, item) {

		$("#table tbody").append("<tr>" +
			"<td>" + item.id + "</td><td  onclick='obtenerPedidos(" + item.id + ")'> " + item.cliente.nombre + "</td><td>"
			+ item.dia + "</td><td>"+ estado[item.cobrado] +
			 "</td><td><button class='btn btn-primary btn-sm' onclick='obtenerPedidos(" + item.id +
			 ")'><i class='bi bi-eye'></i>Ver</button><button class='btn btn-secondary btn-sm' onclick='modoEditarVenta("
			 + item.id + ")'><i class='bi bi-pencil'></i>Editar</button><button class='btn btn-danger btn-sm' onclick='eliminarVenta(" + item.id +
			 ")'><i class='bi bi-trash'></i>Eliminar</button></td></tr>"
		);

		ventas.set(item.id.toString(), item);
	});
}


/**Al mostrar los pedidos debo poder editarlos */

function obtenerPedidos(idventa) {
	window.location = "/agrobalt/pedidos/" + idventa;
}

function obtenerPedidosInpagos(idventa) {
	window.location = "/agrobalt/pedidosinpagos/" + idventa;
}

function obteberListadoDeClientes() {

	$.get("/rest/clientes", function (data, status) {
		$("#ulclientes").empty();
		$.each(data, function (i, item) {

			$("#ulclientes").append(
				'<li><a class="dropdown-item" href="#" onclick="cargarVentasPorCliente(' + item.id + ');">' +
				item.nombre + '</a></li>');

			//cargra clientes en el modal
			$("#inputSelectCliente").append('<option value="' + item.id + '">' + item.nombre + '</option>');
			$("#inputSelectClienteEdit").append('<option value="' + item.id + '">' + item.nombre + '</option>');
		});
	});
}

//modal registrar venta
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

function registrarVenta() {
	let id_cliente = $("#inputSelectCliente").val();
	let fecha = $("#idfecha").val();

	var venta = {
		id_cliente: id_cliente,
		fecha: fecha
	}

	fetch('/rest/ventas/registrar', {
		method: 'POST',
		headers: {
			'Content-Type': 'application/json'
		},
		body: JSON.stringify(venta)
	}).then(function (response) {

		if (!response.ok) {
			throw new Error('Error en la respuesta del servidor');
		}
		return response.text();
	})
		.then(function (texto) {
			window.location.href = texto;
		})
		.catch(function (error) {
			//alert(error.message);
		});
}

function actualizarVenta() {
	let id = $("#idventa").val();
	let id_cliente = $("#inputSelectClienteEdit").val();
	let fecha = $("#idfechaedit").val();

	var venta = {
		id: id,
		id_cliente: id_cliente,
		fecha: fecha
	}

	//console.log(venta);

	fetch('/rest/venta/' + id + '/actualizar', {
		method: 'PUT',
		headers: {
			'Content-Type': 'application/json'
		},
		body: JSON.stringify(venta)
	}).then(function (response) {

		if (!response.ok) {
			throw new Error('Error en la respuesta del servidor');
		} else {
			location.reload();
		}
		return response.text();
	})
		.then(function (texto) {

		})
		.catch(function (error) {
			//alert(error.message);
		});
}

/*funcion editar venta*/
function modoEditarVenta(id) {
	//obtener datos
	let venta = ventas.get(id.toString());
	//console.log(venta);


	//preparar datos para el modal editar
	$("#idventa").val(venta.id);

	var fecha = new Date(venta.fecha);
	$("#idfechaedit").val(fecha.toISOString().slice(0, 10));

	$("#inputSelectClienteEdit").find('option').removeAttr("selected");
	$("#inputSelectClienteEdit option[value=" + venta.cliente.id + "]").attr("selected", true);

	let modal = $("#modaledit");
	modal.show(500);

}

function eliminarVenta(idVenta){
     if (confirm("Cancelar venta") == true) {

           fetch('/rest/venta/' + idVenta +'/eliminar', {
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


