const campoBusqueda= document.getElementById("busqueda");
const contenedorResultados = document.getElementById("resultados");
const estado = document.getElementById("estado");

const csrfToken = document.querySelector('meta[name="_csrf"]').content;
const csrfHeader= document.querySelector('meta[name="_csrf_header"]').content;

let temporizador = null;

function agregarTextoResaltado(elemento, texto, busqueda){
    if(!texto){
        elemento.textContent = "";
        return;
    }
    if(!busqueda){
        elemento.textContent = texto;
        return;
    }

    const textoMinuscula = texto.toLocaleLowerCase("es");
    const busquedaMinuscula = busqueda.toLocaleLowerCase("es");

    let posicion = 0;

    while(posicion < texto.length){
        const coincidencia = textoMinuscula.indexOf(
            busquedaMinuscula, posicion
        );

        if (coincidencia === -1){
            elemento.appendChild(document.createTextNode(texto.substring(posicion)));
            break;
        }

        elemento.appendChild(document.createTextNode(texto.substring(posicion, coincidencia)));
        
        const marca= document.createElement("mark");
        marca.textContent = texto.substring(coincidencia, coincidencia + busqueda.length);
        elemento.appendChild(marca);
        posicion = coincidencia + busqueda.length;
    }
}

function agregarCampo(contenedor, etiqueta, valor, busqueda){
    const parrafo = document.createElement("p");
    const titulo = document.createElement("strong");
    titulo.textContent = etiqueta + ": ";
    const contenido = document.createElement("span");
    agregarTextoResaltado(contenido, valor ?? "", busqueda);

    parrafo.appendChild(titulo);
    parrafo.appendChild(contenido);
    contenedor.appendChild(parrafo);
}

function formatearFecha(fecha){
    if(!fecha){
        return "Sin fecha";
    }
    const fechaObjeto= new Date(fecha);
    if(Number.isNaN(fechaObjeto.getTime())){
        return fecha;
    }
    return fechaObjeto.toLocaleString("es-CL");
}

function mostrarResultados(avistamientos, busqueda){
    contenedorResultados.replaceChildren();
    if(avistamientos.length === 0){
        estado.textContent = "No se encontraron avistamientos";
        return;
    }

    estado.textContent= "Se encontraron " + avistamientos.length+ " avistamiento(s)"
    avistamientos.forEach(avistamiento => {
        const tarjeta = document.createElement("article");
        tarjeta.className = "avistamiento";
        const titulo = document.createElement("h2");
        titulo.textContent ="Avistamiento " + avistamiento.id;
        tarjeta.appendChild(titulo);

        agregarCampo(tarjeta, "Ave", avistamiento.ave, busqueda);
        agregarCampo(tarjeta, "Voluntario", avistamiento.voluntario, busqueda);
        agregarCampo(tarjeta, "Comuna", avistamiento.comuna, busqueda);
        agregarCampo(tarjeta, "Fecha", formatearFecha(avistamiento.fechaHora), "");

        const evaluacion = document.createElement("div");
        evaluacion.className = "evaluacion";
        const promedio = document.createElement("p");
        if(avistamiento.evaluado){
            promedio.textContent = "Promedio de evaluaciones: " + avistamiento.promedio.toFixed(2);
        } else {
            promedio.textContent ="Nota: -";
        }

        evaluacion.appendChild(promedio);
        const formulario = document.createElement("form");
        const etiqueta = document.createElement("label");
        etiqueta.textContent = "Evaluar (1 al 7): ";

        const campoNota = document.createElement("input");
        campoNota.type = "number";
        campoNota.min = "1";
        campoNota.max = "7";
        campoNota.required = true;

        const boton = document.createElement("button");
        boton.type ="submit";
        boton.textContent = "Evaluar";
        
        const mensaje = document.createElement("p");

        etiqueta.appendChild(campoNota);
        formulario.appendChild(etiqueta);
        formulario.appendChild(boton);
        formulario.appendChild(mensaje);
        formulario.addEventListener("submit", async evento => {
            evento.preventDefault();
            const nota = Number(campoNota.value);
            if(!Number.isLong(nota) || nota<1 || nota>7) {
                mensaje.textContent = "La nota debe ser un entero entre 1 y 7";
                return;
            }

            boton.disabled = true;
            mensaje.textContent = "Guardando evaluación";

            try{
                const respuesta = await fetch(
                    '/api/avistamientos/${avisamiento.id}/notas',
                    {
                        method: "POST",
                        headers: {
                            "Content-Type": "application/json",
                            [csrfHeader]: csrfToken
                        },
                        body: JSON.stringify({nota: nota})
                    }
                );
                if (!respuesta.ok){
                    const error = await respuesta.text();
                    throw new Error(error);
                }
                const resultado =await respuesta.json();
                
                promedio.textContent = "Promedio de evaluaciones: " + resultado.promedio.toFixed(2);
                mensaje.textContent = "Evaluación guardada correctamente";
                campoNota.value = "";
            } catch (error){
                mensaje.textContent = error.mensaje ||"No se pudo guardar la evaluación";
            } finally {
                boton.disabled = false;
            }
        });

        evaluacion.appendChild(formulario);
        tarjeta.appendChild(evaluacion);
        contenedorResultados.appendChild(tarjeta);
    });
}

async function buscarAvistamientos() {
    const texto = campoBusqueda.value.trim();
    estado.textContent = "Buscando...";
    contenedorResultados.replaceChildren();
    try{
        const respuesta = await fetch("/api/avistamientos/buscar?texto=" + encodeURIComponent(texto));
        if(!respuesta.ok){
            throw new Error("No se pudo realizar la búsqueda");
        }
        const avistamientos = await respuesta.json();
        mostrarResultados(avistamientos, texto);
    } catch(error){
        estado.textContent = error.mensaje;
    }
}

campoBusqueda.addEventListener("input", () => {
    clearTimeout(temporizador);
    temporizador = setTimeout(()=>{
        buscarAvistamientos();
    }, 300);
});

buscarAvistamientos();