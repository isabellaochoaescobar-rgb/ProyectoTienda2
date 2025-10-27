package model;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

public class Tienda {
    protected String nombre;
    protected String nit;
    protected String direccion;
    private List<Cliente> listaClientes;
    private List<Producto> listaProductos;
    private List<Factura> listaFacturas;

    public Tienda(String nombre, String nit, String direccion) {
        if(nombre==null||nombre.isEmpty()||nit==null||nit.isEmpty()){
            throw new IllegalArgumentException("El campo está vacio");
        }
        this.nombre = nombre;
        this.nit = nit;
        this.direccion = direccion;
        this.listaClientes = new LinkedList<>();
        this.listaFacturas = new LinkedList<>();
        this.listaProductos = new LinkedList<>();
    }

    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = nombre;}

    public String getNit() {return nit;}
    public void setNit(String nit) {this.nit = nit;}

    public String getDireccion() {return direccion;}
    public void setDireccion(String direccion) {this.direccion = direccion;}


    public List<Cliente> getListaClientes() {return listaClientes;}
    public void setListaClientes(List<Cliente> listaClientes) {this.listaClientes = listaClientes;}

    public List<Producto> getListaProductos() {return listaProductos;}
    public void setListaProductos(List<Producto> listaProductos) {this.listaProductos = listaProductos;}

    public List<Factura> getListaFacturas() {return listaFacturas;}
    public void setListaFacturas(List<Factura> listaFacturas) {this.listaFacturas = listaFacturas;}

    //CRUD Cliente

    public String ingresarCliente(Cliente cliente) {
        Optional<Cliente> existente = buscarCliente(cliente.getCedula());
        if (existente.isPresent()) {
            return "El cliente ya está registrado";
        } else {
            listaClientes.add(cliente);
            return "El cliente ha sido registrado exitosamente";
        }
    }

    public Optional<Cliente> buscarCliente(String cedula){
        return listaClientes.stream().filter(cliente -> cliente.getCedula().equals(cedula)).findFirst();
    }

    public String actualizarCliente(String nuevoNombre, String cedulaActual, String nuevaDireccion) {
        Optional<Cliente> clienteEncontrado = buscarCliente(cedulaActual);
        if (clienteEncontrado.isPresent()) {
            Cliente cliente = clienteEncontrado.get();
            cliente.setNombre(nuevoNombre);
            cliente.setDireccion(nuevaDireccion);
            return "La información del cliente se actualizó correctamente.";
        } else {
            return "El cliente no está reistrado";
        }
    }
    public String eliminarCliente(String cedula) {
        Optional<Cliente> clienteEncontrado = buscarCliente(cedula);
        if (clienteEncontrado.isPresent()) {
            listaClientes.remove(clienteEncontrado.get());
            return "El cliente ha sido eliminado.";
        } else {
            return "El cliente no está registrado.";
        }
    }

    //CRUD Producto

    public String ingresarProducto(Producto producto) {
        Optional<Producto> existente = buscarProducto(producto.getCodigo());
        if (existente.isPresent()) {
            return "El producto ya esta registrado.";
        } else {
            listaProductos.add(producto);
            return "El producto ha sido registrado.";
        }
    }

    public Optional<Producto> buscarProducto(String codigo) {
        for (Producto producto : listaProductos) {
            if (producto.getCodigo().equals(codigo)) {
                return Optional.of(producto);
            }
        }
        return Optional.empty();
    }

    public String actualizarProducto(String codigo, String nuevoNombre, double nuevoPrecio) {
        Optional<Producto> productoEncontrado = buscarProducto(codigo);
        if (productoEncontrado.isPresent()) {
            Producto producto = productoEncontrado.get();
            producto.setNombre(nuevoNombre);
            producto.setPrecio(nuevoPrecio);
            return "La información del producto se actualizó correctamente-";
        } else {
            return "El producto no está reistrado.";
        }
    }

    public String eliminarProducto(String codigo) {
        Optional<Producto> productoEncontrado = buscarProducto(codigo);
        if (productoEncontrado.isPresent()) {
            listaProductos.remove(productoEncontrado.get());
            return "El producto ha sido eliminado.";
        } else {
            return "El producto no está registrado.";
        }
    }

    //Generar factura

    public String generarFactura(int numeroFactura, Cliente cliente, List<DetalleFactura> detalles) {
        Optional<Factura> facturaEncontrada = buscarFactura(numeroFactura);
        if (facturaEncontrada.isPresent()) {
            return "Esta factura ya esta registrado.";
        }else{
            Factura factura = new Factura(numeroFactura, java.time.LocalDate.now(), cliente);

            for (DetalleFactura detalle : detalles) {
                factura.agregarDetalle(detalle.getCantidadComprada(),detalle.getListaProductos());
            }

            listaFacturas.add(factura);
            return "La factura ha sido generada correctamente. Total $" + factura.getTotal();

        }

    }

    public Optional<Factura> buscarFactura(int numeroFactura){
        return listaFacturas.stream().filter(cliente -> cliente.getNumeroFactura()==(numeroFactura)).findFirst();
    }

    public void mostrarFacturas() {
        if (listaFacturas.isEmpty()) {
            System.out.println("No hay facturas registradas.");
        } else {
            for (Factura factura : listaFacturas) {
                factura.mostrarFactura();
            }
        }
    }
}
