function mostrarDatosEnTabla(){
    $.get("/rest/tipoinsumo/todos" , function(data, status) {
    		$.each(data, function (i, item) {
                	$("#table_insumos tbody").append("<tr><td>" + item.id + "</td><td>" + item.nombre + "</td><td>" +
                	 item.unidad + "</td><td>" + item.categoria +"</td></tr>");
            });
    });
}

function crearInsumo(){

		let nombre = $("#idnombre").val();
		let unidad = $("#idunidad").val();
		let categoria = $("#idcategoria").val();

		let insumo = {
			nombre : nombre,
			unidad : unidad,
            categoria : categoria
		};

        //console.log(insumo);
		fetch('/rest/tipoinsumo/nuevo', {
			method: 'POST',
			headers: {
				'Content-Type': 'application/json'
			},
			body: JSON.stringify(insumo)
		})
		.then(function(response) {
				informarResultado(response, "mensaje", "El insumo fue creado con exito.", "Error al crear el insumo");

				if (!response.ok) {
					throw new Error('Error en la respuesta del servidor');
				}
				else {
					cargarTipoDeInsumo();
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