var graficoIngresos;
var graficoProduccion;
var indicador;
var boton_siguiente;
var boton_anterior;
let index;
let sizeEsperado = 15;


function cargarHistoricos(indice) {
    $.get("/rest/plantacioneshistoricas?maxResults=15&page=" + indice, function (data, status) {

        $("#table tbody").empty();

        $.each(data, function (i, item) {
            actualizarNavegador(data.length, index, sizeEsperado, indicador, boton_siguiente, boton_anterior);
            $("#table tbody").append("<tr><td>" + item.id + "</td><td onclick='plantacioGestion(" + item.id + ")'>" + item.cultivo.nombre +
                "</td><td>" + item.surcos + "</td><td>" + item.fechaplantacion.substring(0, 10) + "</td><td>" +
                item.cuadro + "</td><td>" + item.estado + "</td><td><button onclick='editarPlantacion(" + item.id + ")' " +
                "class='btn btn-secondary btn-sm'>Editar</button></td></tr>");
        });

    });
}

function cargarHistoricosByCultivo(idCultivo) {
    $.get("/rest/plantaciones/cultivo?page=0&idCultivo=" + idCultivo, function (data, status) {

        $("#table tbody").empty();

        $.each(data, function (i, item) {

            $("#table tbody").append("<tr><td>" + item.id + "</td><td onclick='plantacioGestion(" + item.id + ")'>" + item.cultivo.nombre +
                "</td><td>" + item.surcos + "</td><td>" + item.fechaplantacion.substring(0, 10) + "</td><td>" +
                item.cuadro + "</td><td>" + item.estado + "</td><td><button onclick='editarPlantacion(" + item.id + ")' " +
                "class='btn btn-secondary btn-sm'>Editar</button></td></tr>");
        });

    });
}

function pagSiguiente() {
    index++;
    cargarHistoricos(index); 
}

function pagAnterior() {
    index--;
    cargarHistoricos(index); 
}

function cargarTipoDeCultivos() {
    $.get("/rest/plantas", function (data, status) {
        $.each(data, function (i, item) {
            $("#tipocultivo").append("<option value='" + item.id + "'>" + item.nombre + "</option>");
        });
    });
}

function cargarGraficos() {
    let coloreador = new RandomColor();

    graficoIngresos = new GraficoBar2d('Plantaciones', 'Ingreso cantero - Plantaciones', 'myChartIngresos', coloreador);
    graficoProduccion = new GraficoBar2d('Plantaciones', 'Produccion cantero - Plantaciones', 'myChartProductos', coloreador);

    $.get("/rest/plantaciones/ingresos", function (data, status) {
        graficoIngresos.graficar(data);
    });


    $.get("/rest/plantaciones/produccion", function (data, status) {
        graficoProduccion.graficar(data);
    });
}

function plantacioGestion(id) {
    location.href = "/agrobalt/plantaciongestion/" + id;
}