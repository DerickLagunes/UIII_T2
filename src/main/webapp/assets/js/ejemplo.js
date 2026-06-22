document.getElementById("btn").addEventListener(
    "click", miFuncion
);

function miFuncion(){
        let contenedor = document.getElementById("contenido");
        let nuevo = document.createElement("img");

        nuevo.setAttribute("src","img/1.jpg");
        nuevo.setAttribute("class", "col-4");

        contenedor.appendChild(nuevo);
}

//Utilizando la sintaxis moderna de funciones flecha (Arrow Functions) de JavaScript,
// transforme la siguiente declaración tradicional en una alternativa compacta de una
// sola línea:

function doble(v) {
        return v * 2;
}

let doble = (v) => v * 2;
