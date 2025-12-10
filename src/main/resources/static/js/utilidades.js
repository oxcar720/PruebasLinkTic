const MODO = {
    CREAR: 1,
    ACTUALIZAR: 2,
    DETALLES: 3
};

class ControlTablaProducto {
    constructor() {
        this.paginaActual = 0;
        this.paginaTamanio = 10;
        this.tbody = document.querySelector("#tablaProductos tbody");
        this.inputTamanio = document.querySelector('input.inputtamanio');
        this.paginaValueSpan = document.querySelector('span#paginaValue');
        this.modalCrearProducto = document.querySelector('#modalCrearProducto');

        this.idProductoActualizar = this.modalCrearProducto.querySelector("#idProductoActualizar");
        this.nombreProducto = this.modalCrearProducto.querySelector("#nuevoNombreProducto");
        this.descripcionProducto = this.modalCrearProducto.querySelector("#nuevoDescripcionProducto");
        this.precioProducto = this.modalCrearProducto.querySelector("#nuevoPrecioProducto");
        this.cantidadProducto = this.modalCrearProducto.querySelector("#nuevoStockProducto");
        this.titleProducto = this.modalCrearProducto.querySelector(".titleProducto");
        this.formAction = this.modalCrearProducto.querySelector("#formCrearProducto");
        this.divId = this.modalCrearProducto.querySelector(".idProductoActualizar");
        this.botonGuardar = this.modalCrearProducto.querySelector("#formCrearProducto button[type='submit']");

        this.inicializar();
    }

    resetFormulario() {
        this.idProductoActualizar.textContent = "";
        this.nombreProducto.value = "";
        this.descripcionProducto.value = "";
        this.precioProducto.value = "";
        this.cantidadProducto.value = "";
    }

    habilitarInputs(estado) {
        this.nombreProducto.disabled = !estado;
        this.descripcionProducto.disabled = !estado;
        this.precioProducto.disabled = !estado;
        this.cantidadProducto.disabled = !estado;
    }

    mostrarBotonGuardar(estado) {
        this.botonGuardar.style.display = estado ? "block" : "none";
    }

    async cargarDatosProducto(id) {
        const resp = await this.callBack('GET', '/producto/' + id);
        if (!resp || !resp.data) return null;
        const d = resp.data.attributes;
        this.idProductoActualizar.textContent = d.idProducto ?? id;
        this.nombreProducto.value = d.nombre;
        this.descripcionProducto.value = d.descripcion;
        this.precioProducto.value = d.valor;
        this.cantidadProducto.value = d.cantidad;
        return d;
    }

    modoCrear() {
        this.titleProducto.textContent = "Crear Producto";
        this.divId.style.display = "none";
        this.habilitarInputs(true);
        this.mostrarBotonGuardar(true);

        this.formAction.onsubmit = (e) => {
            e.preventDefault();
            this.crearProducto();
        };
    }

    async modoActualizar(id) {
        this.titleProducto.textContent = "Actualizar Producto";
        this.divId.style.display = "flex";
        this.habilitarInputs(true);
        this.mostrarBotonGuardar(true);

        const datos = await this.cargarDatosProducto(id);
        if (!datos) {
            this.mostrarMensaje("Error al obtener datos del producto", true);
            return;
        }

        this.formAction.onsubmit = (e) => {
            e.preventDefault();
            this.actualizarProducto(id);
        };
    }

    async modoDetalles(id) {
        this.titleProducto.textContent = "Detalles del Producto";
        this.divId.style.display = "flex";
        this.habilitarInputs(false);
        this.mostrarBotonGuardar(false);

        const datos = await this.cargarDatosProducto(id);
        if (!datos) {
            this.mostrarMensaje("Error al obtener detalles", true);
        }

        this.formAction.onsubmit = (e) => e.preventDefault(); // No hace nada
    }

    async mostrarPanelProducto(id = null, modo = MODO.CREAR) {
        const visible = this.modalCrearProducto.style.display === "flex";
        this.modalCrearProducto.style.display = visible ? "none" : "flex";

        if (visible) return;

        this.resetFormulario();

        switch (modo) {
            case MODO.CREAR:
                this.modoCrear();
                break;
            case MODO.ACTUALIZAR:
                await this.modoActualizar(id);
                break;
            case MODO.DETALLES:
                await this.modoDetalles(id);
                break;
        }
    }

    async crearProducto(){
        const nombre = this.nombreProducto.value;
        const descripcion = this.descripcionProducto.value;
        const valor = this.precioProducto.value;
        const cantidad = this.cantidadProducto.value;

        const resp = await this.callBack('POST', "/producto/crear", {
            nombre, descripcion, valor, cantidad
        });

        if(resp?.data?.attributes?.idProducto){
            this.mostrarMensaje("Producto creado correctamente");
            this.mostrarPanelProducto(); // cerrar
            this.actualizarCarga();
        }else{
            this.mostrarMensaje("Error creando Producto", true);
        }
    }

    async actualizarProducto(id){
        const nombre = this.nombreProducto.value;
        const descripcion = this.descripcionProducto.value;
        const valor = this.precioProducto.value;
        const cantidad = this.cantidadProducto.value;

        const resp = await this.callBack('PUT','/producto/actualizar',{
            idProducto:id, nombre, valor, cantidad, descripcion
        });

        if(resp?.data?.attributes?.idProducto){
            this.mostrarMensaje("Producto actualizado correctamente");
            this.mostrarPanelProducto(); // cerrar
            this.actualizarCarga();
        }else{
            this.mostrarMensaje("Error actualizando el producto.");
        }
    }

    detallesProducto(id){
        this.mostrarPanelProducto(id, MODO.DETALLES);
    }

    async callBack(metodo, url, body = undefined) {
        try {
            const opciones = {
                method: metodo,
                headers: {
                    'Content-Type': 'application/json',
                    'x-api-key': window.temporal.key
                }
            };
            if (body) opciones.body = JSON.stringify(body);

            const res = await fetch(url, opciones);
            if(res.status === 204) return {ok:true}
            const data = await res.json();
            if(data.error){
                this.mostrarMensaje(data.error, true);
                return null;
            }
            return data;
        } catch (error) {
            console.error("Error en callBack:", error);
            this.mostrarMensaje(error.mensaje, true);
            return null;
        }
    }
    navegacion(num){
        this.paginaActual+=num;
        if(this.paginaActual<0 || this.paginaActual >= this.paginaTotalPaginas){
            this.paginaActual+=-num;
            return;
        }
        this.cargarProductos(this.paginaActual);
    }
    ajustarTamanio(){
        const nuevoValor = this.inputTamanio.value;
        if(nuevoValor>0){
            this.paginaTamanio = nuevoValor;
            this.cargarProductos(0);
        }else{
            this.inputTamanio.value=this.paginaTamanio;
        }
    }
    actualizarCarga(){
        this.cargarProductos(this.paginaActual);
    }
    mostrarMensaje(mensaje, esError = false, duracion=10000) {
        const div = document.getElementById('mensaje');
        if (!div) return;
        div.textContent = mensaje;
        div.className = esError ? 'mensaje error' : 'mensaje exito';
        setTimeout(()=>{
            div.textContent='';
            div.className='';
        }, duracion)
    }
    async eliminarProducto(id){
        console.log("Eliminar producto", id);
        if(confirm("¿Estas segurod e eliminar este producto?")){
            const resp = await this.callBack("DELETE", "/producto/eliminar/"+id);
            if(resp.ok){
                this.actualizarCarga();
                this.mostrarMensaje("Producto eliminado correctamente.");
            }
        }
    }
    async cargarProductos(delapagina = 0) {
        this.paginaActual = delapagina;
        const url = `/producto/listar?pagina=${this.paginaActual}&tamanio=${this.paginaTamanio}`;
        const resp = await this.callBack('GET', url);
        if(resp && Array.isArray(resp.data) && resp.data.length > 0){
            const data = resp.data;
            this.tbody.innerHTML = '';
            data.forEach(d=>{
                const fila = document.createElement('tr');
                fila.innerHTML = `
                    <td>${d.id}</td>
                    <td class="nombre">${d.attributes.nombre}</td>
                    <td>${d.attributes.valor}</td>
                    <td class="descripcion">${d.attributes.descripcion}</td>
                    <td>${d.attributes.cantidad}</td>
                    <td class="acciones">
                        <button onclick="window.controlProducto.mostrarPanelProducto(${d.id}, MODO.DETALLES)">Detalles</button>
                        <button onclick="window.controlProducto.mostrarPanelProducto(${d.id}, MODO.ACTUALIZAR)">Actualizar</button>
                        <button onclick="window.controlProducto.eliminarProducto(${d.id})">Eliminar</button>
                    </td>
                `;
                this.tbody.appendChild(fila);
            });
        } else {
            this.tbody.innerHTML = `<tr><td colspan="6">No hay productos disponibles</td></tr>`;
        }
        const { pagina, tamanio, totalElementos, totalPaginas } = resp?.meta || {};
        this.paginaActual = pagina ?? this.paginaActual;
        this.paginaTamanio = tamanio ?? this.paginaTamanio;
        this.paginaTotalElements = totalElementos ?? this.paginaTotalElements;
        this.paginaTotalPaginas = totalPaginas ?? this.paginaTotalPaginas;

        this.paginaValueSpan.textContent="pagina: "+(this.paginaActual+1)+" / "+(this.paginaTotalPaginas);
    }
    inicializar() {
        this.cargarProductos(0);
        if (this.inputTamanio) {
            this.inputTamanio.value=10;
            this.inputTamanio.addEventListener('input', function() {
                this.value = this.value.replace(/\D/g, '');
            });
        }
    }
}

document.addEventListener('DOMContentLoaded', () => {
    window.controlProducto = new ControlTablaProducto();
});