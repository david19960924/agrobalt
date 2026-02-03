function cargarTablaEmpleados(){
    // URL de la API
    const apiUrl = '/rest/empleados/todos';

    // Hacer una solicitud GET a la API
    fetch(apiUrl)
      .then(response => {
        // Verificar si la respuesta es exitosa (código de estado en el rango 200-299)
        if (!response.ok) {
          throw new Error('Network response was not ok ' + response.statusText);
        }
        // Convertir la respuesta a JSON
        return response.json();
      })
      .then(data => {
        // Manipular los datos obtenidos
        console.log(data);
        insertDataIntoTable(data);
      })
      .catch(error => {
        // Manejar errores
        console.error('There was a problem with the fetch operation:', error);
      });
}

function insertDataIntoTable(data) {
    const tableBody = document.querySelector('#table tbody');
    tableBody.innerHTML = ''; // Limpiar tabla antes de agregar nuevos datos

    data.forEach(item => {
        const row = document.createElement('tr');
        row.innerHTML = `
            <td>${item.id}</td>
            <td>${item.nombre}</td>
            <td>${item.salario}</td>
        `;
        tableBody.appendChild(row);
    });
}