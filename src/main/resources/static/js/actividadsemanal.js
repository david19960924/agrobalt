
function copiar(id){
     const boleta = document.getElementById('cuenta' + id);

     const range = document.createRange();
     range.selectNode(boleta);

     window.getSelection().removeAllRanges();
     window.getSelection().addRange(range);

     document.execCommand('copy');

     window.getSelection().removeAllRanges();

     $("#copy" + id).text('\u2714 Copiado!');

     setTimeout(function() {$("#copy" + id).text('Copiar');}, 3000);
}

var pedidos;

/*function cargarCuentas(semanaPrevias){
    pedidos = new Map();

    let id_bloque = "cuentas";
    let presentacion;
    let cuenta;
    let interacciones;
    let totalsemana = 0;

    $.get("/rest/cuentas/semana/" + semanaPrevias, function(data, status) {
    		$("#" + id_bloque).empty();
    		$.each(data, function(i, item) {

                interacciones = '<div class="d-flex justify-content-start">'
                + '<button type="button" id="copy' + i + '" class="btn btn-outline-primary" onclick="copiar('+ i +')">Copiar</button>'
                + '</div>';

                cuenta = '<div id="cuenta' + i + '">' + item.cliente.nombre +'</div>';
                totaldiv = '<div id="total' + i + '"></div>';
                presentacion = '<div class="my-3"><div class="border col col-lg-6  bg-light">' + cuenta + '</div>' + totaldiv + '</div>';

                $("#" + id_bloque).append(interacciones);
                $("#" + id_bloque).append(presentacion);

                 let venta;

                 $.each(item.ventas, function(j, item) {

                         venta = '<p id="ventacobrado' + i + '-' + j +'" class="text-start">' +item.dia + '</p>';
                         $("#cuenta" + i).append(venta);

                         let pedido;

                         if(item.cobrado == 1){
                                 $.each(item.pedidos, function(k, item){
                                       pedido = '<br><span>  &nbsp;  &nbsp;'+ item.producto.nombre_gondola + ' &nbsp;  &nbsp;cant: ' + item.cantidad +
                                        ' p/u: ' + item.precio + ' total: ' + item.monto + '</span>';

                                       $("#ventacobrado" + i + '-' + j).append(pedido);

                                       //sumar la cantidad de productos enviados
                                       sumarPedidos(item.producto.nombre, item.cantidad);
                                 });
                         }else{
                                $.each(item.pedidos, function(k, item){
                                      pedido = '<br><span>  &nbsp;  &nbsp;' + item.producto.nombre_gondola + ' ' + item.cantidad + '</span>';
                                       $("#ventacobrado" + i + '-' + j).append(pedido);
                                         $("#ventacobrado" + i + '-' + j).attr("class","text-start bg-info");
                                      //sumar la cantidad de productos enviados
                                      sumarPedidos(item.producto.nombre, item.cantidad);
                                 });
                         }

                 });

                 $("#total" + i).append("total:" + item.pago);
                 totalsemana += item.pago;
    		});

    		$("#" + id_bloque).append("<div class='bg-success'>Ingreso semanal:" + totalsemana + " </div>");

    		//tabla de productos enviados
    		$("#" + id_bloque).append("<table id='tabla' class = 'table table-bordered'></table>");
    		$("#tabla").append("<tr><th>Producto</th><th>Cantidad</th></tr>");

    		calcularTotal();
    });

}*/

function cargarBoletasSemanal(selectedDate){
    pedidos = new Map();

    let id_bloque = "cuentas";
    let presentacion;
    let cuenta;
    let interacciones;
    let totalsemana = 0;
    const [year, month, day] = selectedDate.split('-');

    $.get("/rest/cuentas/fecha?año=" + year + "&mes=" + month + "&dia=" + day, function(data, status) {
    		$("#" + id_bloque).empty();
    		$.each(data, function(i, item) {

                interacciones = '<div class="d-flex justify-content-start">'
                + '<button type="button" id="copy' + i + '" class="btn btn-outline-primary" onclick="copiar('+ i +')">Copiar</button>'
                + '</div>';

                cuenta = '<div id="cuenta' + i + '">' + item.cliente.nombre +'</div>';
                totaldiv = '<div id="total' + i + '"></div>';
                presentacion = '<div class="my-3"><div class="border col col-lg-6  bg-light">' + cuenta + '</div>' + totaldiv + '</div>';

                $("#" + id_bloque).append(interacciones);
                $("#" + id_bloque).append(presentacion);

                 let venta;

                 $.each(item.ventas, function(j, item) {

                         venta = '<p id="ventacobrado' + i + '-' + j +'" class="text-start">' +item.dia + '</p>';
                         $("#cuenta" + i).append(venta);

                         let pedido;

                         if(item.cobrado == 1){
                                 $.each(item.pedidos, function(k, item){
                                       pedido = '<br><span>  &nbsp;  &nbsp;'+ item.producto.nombre_gondola + ' &nbsp;  &nbsp;cant: ' + item.cantidad +
                                        ' p/u: ' + item.precio + ' total: ' + item.monto + '</span>';

                                       $("#ventacobrado" + i + '-' + j).append(pedido);

                                       //sumar la cantidad de productos enviados
                                       sumarPedidos(item.producto.nombre, item.cantidad);
                                 });
                         }else{
                                $.each(item.pedidos, function(k, item){
                                      pedido = '<br><span>  &nbsp;  &nbsp;' + item.producto.nombre_gondola + ' ' + item.cantidad + '</span>';
                                       $("#ventacobrado" + i + '-' + j).append(pedido);
                                         $("#ventacobrado" + i + '-' + j).attr("class","text-start bg-info");
                                      //sumar la cantidad de productos enviados
                                      sumarPedidos(item.producto.nombre, item.cantidad);
                                 });
                         }

                 });

                 $("#total" + i).append("total:" + item.pago);
                 totalsemana += item.pago;
    		});

    		$("#" + id_bloque).append("<div class='bg-success'>Ingreso semanal:" + totalsemana + " </div>");

    		//tabla de productos enviados
    		$("#" + id_bloque).append("<table id='tabla' class = 'table table-bordered'></table>");
    		$("#tabla").append("<tr><th>Producto</th><th>Cantidad</th></tr>");

    		calcularTotal();
    });
}

function sumarPedidos(key, cantidad){
    if(pedidos.get(key) == undefined){
        pedidos.set(key,cantidad);
    }else{
        pedidos.set(key, pedidos.get(key) + cantidad);
    }
}

function calcularTotal(){
    let total = 0;
    for (let [key, value] of pedidos) {
       $("#tabla").append("<tr><td>" + key + "</td><td>" + value + "</td></tr>");
       total += value;
    }
    $("#tabla").append("<tr><th>Total</th><th>" + total + "</th></tr>");
}

function establecerFecha(){
    const dateInput = document.getElementById('idfecha');
    const today = new Date();

    // Formatear la fecha a "YYYY-MM-DD"
    const formattedDate = today.toISOString().split('T')[0];
    //console.log(formattedDate);
    //console.log(dateInput);
    // Asignar el valor al input
    dateInput.value = formattedDate;

    dateInput.addEventListener('change', (event) => {
                // Obtener la fecha seleccionada
                const selectedDate = event.target.value;

                // Mostrar un mensaje con alert
                //alert(`Has seleccionado la fecha: ${formattedDate}`);
                cargarBoletasSemanal(selectedDate);
    });

    cargarBoletasSemanal(dateInput.value);
}
