
function cargarDatos() {
	$.get("/rest/clientes", function(data, status) {
		
		$("#table_clientes tbody").empty();

          // Recorremos los datos recibidos y los agregamos a la tabla
          $.each(data, function(i, item) {
            $("#table_clientes tbody").append("<tr><td>" + item.id + "</td><td>" + item.nombre + "</td></tr>");
          });
	});
}

function registrarCliente(){
	
    var formulario = document.getElementById('formulario');
   
    var datos = {
        nombre: formulario.elements.nombre.value,
    };
   
    fetch('/rest/cliente/registrar', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(datos)
    })
    .then(function(response) {
        if (!response.ok) {
            throw new Error('Error en la respuesta del servidor');
        }
        else{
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


/**grafico cliente */
function cargarGrafico() {
	const titulo = 'Ingreso';
	const text = 'Cliente / ingreso';


	$.get("/rest/clientes/ingreso", function(data, status) {
		graficar(data, 'myChart', titulo, text);

	});
}


