/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package aa4_woodshops;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Chic
 */
public class AA4_WoodShops {
    private List<Tienda> tiendas;
    private List<Cliente> clientes;
    private Scanner scanner;

    public AA4_WoodShops() {
        this.tiendas = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public List<Tienda> getTiendas() {
        return tiendas;
    }

    public void setTiendas(List<Tienda> tiendas) {
        this.tiendas = tiendas;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public void setClientes(List<Cliente> clientes) {
        this.clientes = clientes;
    }


    public void menuPrincipal() {
        int opcion;

        do {
            System.out.println("\n");
            System.out.println("----------------------------------------");
            System.out.println("|            WOODSHOP MENÚ              |");
            System.out.println("----------------------------------------");
            System.out.println("\n");
            System.out.println("-----------------------------------------");
            System.out.println("|            Menú Productos              |");
            System.out.println("-----------------------------------------");
            System.out.println("1. Cargar datos iniciales");
            System.out.println("2. Añadir nuevo producto en tienda");
            System.out.println("3. Listar productos de una tienda");
            System.out.println("4. Mostrar Stock de producto por código");
            System.out.println("----------------------------------------");
            System.out.println("|       Menú Clientes y Tickets        |");
            System.out.println("----------------------------------------");
            System.out.println("5. Añadir nuevo cliente");
            System.out.println("6. Listar clientes");
            System.out.println("7. Añadir ticket en tienda");
            System.out.println("8. Listar y filtrar tickets");
            System.out.println("9. Salir del programa");
            System.out.println("----------------------------------------");
            System.out.print("Elige una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    cargarDatosIniciales();
                    System.out.println("Pulse Enter para continuar...");
                    scanner.nextLine();
                    break;
                case 2:
                    anadirProductoTienda();
                    System.out.println("Pulse Enter para continuar...");
                    scanner.nextLine();
                    break;
                case 3:
                    listarProductosEnTienda();
                    System.out.println("Pulse Enter para continuar...");
                    scanner.nextLine();
                    break;
                case 4:
                    mostrarStockPorCodigo();
                    System.out.println("Pulse Enter para continuar...");
                    scanner.nextLine();
                    break;
                case 5:
                    anadirNuevoCliente();
                    System.out.println("Pulse Enter para continuar...");
                    scanner.nextLine();
                    break;
                case 6:
                    listarClientes();
                    System.out.println("Pulse Enter para continuar...");
                    scanner.nextLine();
                    break;
                case 7:
                    anadirTicketTienda();
                    System.out.println("Pulse Enter para continuar...");
                    scanner.nextLine();
                    break;
                case 8:
                    filtrarTickets();
                    System.out.println("Pulse Enter para continuar...");
                    scanner.nextLine();
                    break;

                case 9:
                    System.out.println("Gracias por confiar en WoodShop!!");
                    break;

                default:
                    System.out.println("Opción no válida");
            }
        } while (opcion != 9);
    }

    public void cargarDatosIniciales() {
        System.out.println("Cargando proveedores, productos y tiendas...");

        Proveedor proveedor1 = new Proveedor("12345678A", "Maderas SL");
        Proveedor proveedor2 = new Proveedor("23456789B", "Barnices Toledo");
        Proveedor proveedor3 = new Proveedor("34567890C", "Muebles Maruja Pla");

        Tienda tiendaBarcelona = new Tienda("Mi Hogar - Barcelona", null);
        Tienda tiendaTarragona = new Tienda("Mi Hogar - Tarragona", null);

        Tablero tablero1 = new Tablero("43654T", "Tablero Mediano", proveedor1, 34.50, 30, 12, 20.5, TipoTablero.Contrachapado);
        Barniz barniz1 = new Barniz("45346E", "Barniz Protector", proveedor2, 43.5, 50, 500, Color.Incoloro);
        Articulo articulo1 = new Articulo("94736Q", "Mesa de Jardín", proveedor3, 70.95, 20, Articulos.Mesa);

        tiendaBarcelona.anadirProducto(tablero1);
        tiendaBarcelona.anadirProducto(barniz1);
        tiendaBarcelona.anadirProducto(articulo1);

        Tablero tablero1Tarragona = new Tablero("43654T", "Tablero Mediano", proveedor1, 30.0, 50, 12, 20.5, TipoTablero.Contrachapado);
        Barniz barniz1Tarragona = new Barniz("45346E", "Barniz Protector", proveedor2, 50.75, 20, 500, Color.Incoloro);
        Articulo articulo1Tarragona = new Articulo("94736Q", "Mesa de Jardín", proveedor3, 60.5, 30, Articulos.Mesa);

        tiendaTarragona.anadirProducto(tablero1Tarragona);
        tiendaTarragona.anadirProducto(barniz1Tarragona);
        tiendaTarragona.anadirProducto(articulo1Tarragona);

        tiendas.add(tiendaBarcelona);
        tiendas.add(tiendaTarragona);

        System.out.println("Datos iniciales:");
        System.out.println("--------------------------");
        System.out.println("PROVEEDORES");
        System.out.println(proveedor1.getNombre() + " - " + proveedor1.getNif());
        System.out.println(proveedor2.getNombre() + " - " + proveedor2.getNif());
        System.out.println(proveedor3.getNombre() + " - " + proveedor3.getNif());
        System.out.println("----------------------------");
        System.out.println("TIENDAS");
        System.out.println(tiendaBarcelona.getNombre());
        System.out.println(tiendaTarragona.getNombre());
        System.out.println("------------------------------");
        System.out.println("PRODUCTOS POR TIENDA");
        System.out.println("Número de productos totales en " + tiendaBarcelona.getNombre() + ": " + tiendaBarcelona.getProductos().size());
        System.out.println("Número de productos totales en " + tiendaTarragona.getNombre() + ": " + tiendaTarragona.getProductos().size());

        System.out.println("--------------------------------");

    }

    public void anadirProductoTienda() {
        System.out.println("----AÑADIR NUEVO PRODUCTO A TIENDA----");

        if (tiendas.isEmpty()) {
            System.out.println("No hay tiendas disponibles en la lista");
            return;

        }
//------Elección de tienda-------
        System.out.println("----LISTA DE TIENDAS----");
        for (int i = 0; i < tiendas.size(); i++) {
            System.out.println((i + 1) + ". " + tiendas.get(i).getNombre());
        }

        System.out.print("Seleccione el número de la tienda:");
        int numeroTienda = scanner.nextInt() - 1;
        scanner.nextLine(); //Limpiamos el buffer para futuras elecciones.

        if (numeroTienda < 0 || numeroTienda >= tiendas.size()) {
            System.out.println("Tienda no disponible");
            return;
        }

        Tienda tiendaElegida = tiendas.get(numeroTienda);

//-------Elegir tipo y datos comunes del producto para añadir a la tienda

        System.out.println("\nTipo de producto:");
        System.out.println("1. Tablero");
        System.out.println("2. Barniz");
        System.out.println("3. Artículo");
        System.out.print("Seleccione producto (número): ");
        int tipoProducto = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Código: ");
        String codigo = scanner.nextLine();

        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine();

        System.out.print("NIF Proveedor: ");
        String nif = scanner.nextLine();
        ;

        System.out.print("Nombre proveedor: ");
        String nombreProveedor = scanner.nextLine();

        System.out.print("Precio: ");
        double precioVenta = scanner.nextDouble();

        System.out.print("Stock: ");
        int stock = scanner.nextInt();

//--------Creación del nuevo proveedor

        Proveedor proveedor = new Proveedor(nif, nombreProveedor);

//--------Introducir datos específicos según el tipo de producto elegido

        Producto nuevoProducto = null;

        switch (tipoProducto) {
            case 1:
                System.out.println("Altura (cm): ");
                double altura = scanner.nextDouble();

                System.out.println("Anchura (cm): ");
                double anchura = scanner.nextDouble();

                System.out.println("Elige el tipo de tablero:");
                System.out.println("1. Aglomerado");
                System.out.println("2. Contrachapado");
                System.out.println("3. MDF");
                System.out.print("Seleccione opción: ");
                int opcionTablero = scanner.nextInt();

                TipoTablero tipoTablero = null;
                switch (opcionTablero) {
                    case 1:
                        tipoTablero = TipoTablero.Aglomerado;
                        break;
                    case 2:
                        tipoTablero = TipoTablero.Contrachapado;
                        break;
                    case 3:
                        tipoTablero = TipoTablero.MDF;
                        break;
                }

                nuevoProducto = new Tablero(codigo, descripcion, proveedor, precioVenta, stock, altura, anchura, tipoTablero);
                break;

            case 2:
                System.out.print("Mililitros: ");
                int mililitros = scanner.nextInt();

                System.out.println("Elige Color del barniz: ");
                System.out.println("1. Incoloro");
                System.out.println("2. Caoba");
                System.out.println("3. Nogal");
                System.out.println("4. Ambar");
                System.out.print("Seleccione opción: ");
                int opcionColor = scanner.nextInt();

                Color color = null;
                switch (opcionColor) {
                    case 1:
                        color = Color.Incoloro;
                        break;
                    case 2:
                        color = Color.Caoba;
                        break;
                    case 3:
                        color = Color.Nogal;
                        break;
                    case 4:
                        color = Color.Ambar;
                        break;
                }

                nuevoProducto = new Barniz(codigo, descripcion, proveedor, precioVenta, stock, mililitros, color);
                break;

            case 3:
                System.out.println("Elige el tipò de artículo: ");
                System.out.println("1. Estantería");
                System.out.println("2. Mesa");
                System.out.println("3. Silla");
                System.out.println("4. Armario");
                System.out.println("5. Cajón");
                System.out.println("6. Puerta");
                System.out.print("Seleccione opción: ");
                int opcionArticulo = scanner.nextInt();

                Articulos articulo = null;
                switch (opcionArticulo) {
                    case 1:
                        articulo = Articulos.Estanteria;
                        break;
                    case 2:
                        articulo = Articulos.Mesa;
                        break;
                    case 3:
                        articulo = Articulos.Silla;
                        break;
                    case 4:
                        articulo = Articulos.Armario;
                        break;
                    case 5:
                        articulo = Articulos.Cajon;
                        break;
                    case 6:
                        articulo = Articulos.Puerta;
                        break;
                }

                nuevoProducto = new Articulo(codigo, descripcion, proveedor, precioVenta, stock, articulo);
                break;

            default:
                System.out.println("La opción elegida no es válida");
                return;
        }

        tiendaElegida.anadirProducto(nuevoProducto);
        System.out.println("Se ha añadido el producto en la tienda " + tiendaElegida.getNombre() + " correctamente");
    }

    public void listarProductosEnTienda() {
        System.out.println("----LISTA DE PRODUCTOS EN TIENDA----");

        if (tiendas.isEmpty()) {
            System.out.println("No hay tiendas disponibles.");
            return;
        }

        System.out.println("Lista de tiendas: ");
        for (int i = 0; i < tiendas.size(); i++) {
            System.out.println((i + 1) + ". " + tiendas.get(i).getNombre());
        }

        System.out.print("Introduzca el número de la tienda: ");
        int eleccionTienda = scanner.nextInt();
        scanner.nextLine();

        if (eleccionTienda < 0 || eleccionTienda >= tiendas.size()) {
            System.out.println("Tienda no disponible");
            return;
        }

        Tienda tiendaElegida = tiendas.get(eleccionTienda - 1);

        System.out.println("Filtrar por tipo de producto:");
        System.out.println("1. Tableros");
        System.out.println("2. Barnices");
        System.out.println("3. Artículos");
        System.out.println("4. Todos los productos");
        System.out.print("Seleccione el tipo: ");
        int eleccionTipo = scanner.nextInt();

        List<Producto> mostrarProductos = new ArrayList<>();

        switch (eleccionTipo) {
            case 1:
                mostrarProductos = tiendaElegida.listarTipo(Tablero.class);
                System.out.println("----Tableros en " + tiendaElegida.getNombre() + "----");
                break;
            case 2:
                mostrarProductos = tiendaElegida.listarTipo(Barniz.class);
                System.out.println("----Barnices en " + tiendaElegida.getNombre() + "----");
                break;
            case 3:
                mostrarProductos = tiendaElegida.listarTipo(Articulo.class);
                System.out.println("----Artículos en " + tiendaElegida.getNombre() + "----");
                break;
            case 4:
                mostrarProductos = tiendaElegida.getProductos();
                System.out.println("----Productos en " + tiendaElegida.getNombre() + "----");
                break;
            default:
                System.out.println("Esta opción no es válida");
                return;
        }

        if (mostrarProductos.isEmpty()) {
            System.out.println("No hay productos en esta tienda");
        } else {
            for (Producto p : mostrarProductos) {
                System.out.println("Código: " + p.getCodigo());
                System.out.println("Descripción: " + p.getDescripcion());
                System.out.println("Precio: " + p.getPrecioVenta());
                System.out.println("Stock: " + p.getStock());
                System.out.println("Proveedor: " + p.getNombreProveedor());

                if (p instanceof Tablero) {
                    Tablero t = (Tablero) p;
                    System.out.println("Altura: " + t.getAltura() + "cm.");
                    System.out.println("Anchura: " + t.getAncho() + "cm.");
                    System.out.println("Tipo: " + t.getTipoTablero() + ".");
                    System.out.println("--------------------------------------");
                } else if (p instanceof Barniz) {
                    Barniz b = (Barniz) p;
                    System.out.println("Mililitros: " + ((Barniz) p).getMililitros() + "ml.");
                    System.out.println("Color: " + ((Barniz) p).getColor());
                    System.out.println("--------------------------------------");
                } else if (p instanceof Articulo) {
                    Articulo a = (Articulo) p;
                    System.out.println("Tipo de artículo: " + a.getArticulo());
                    System.out.println("--------------------------------------");
                }
            }
        }
    }

    public void mostrarStockPorCodigo() {
        System.out.print("Introduce el código del producto: ");
        String codigo = scanner.nextLine();

        boolean codigoEncontrado = false;

        for (Tienda tienda : tiendas) {
            for (Producto p : tienda.getProductos()) {
                if (p.getCodigo().equals(codigo)) {
                    System.out.println("Tienda: " + tienda.getNombre());
                    System.out.println("Stock: " + p.getStock());
                    System.out.println("Precio: " + p.getPrecioVenta());

                    codigoEncontrado = true;
                }
            }
        }

        if (!codigoEncontrado) {
            System.out.println("No hay ningún producto con el código " + codigo + " en la lista de tiendas");
        }
    }

    public void anadirNuevoCliente() {

        System.out.println("\n");
        System.out.print("Introduce el nif del cliente nuevo: ");
        String nif = scanner.nextLine();

        System.out.print("Introduce el nombre del cliente: ");
        String nombre = scanner.nextLine();

        System.out.println("¿Qué tipo de cliente es");
        System.out.println("1. Profesional");
        System.out.println("2. WoodFriend");
        System.out.print("Elige el número del tipo: ");
        int eleccionTipo = scanner.nextInt();
        scanner.nextLine();

        if (eleccionTipo == 1) {
            System.out.println("Descuento de cliente: ");
            double descuento = scanner.nextDouble();
            scanner.nextLine();

            Cliente clienteProfesional = new ClienteProfesional(nif, nombre, descuento);
            clientes.add(clienteProfesional);
            System.out.println("Nuevo cliente introducido!");
        } else if (eleccionTipo == 2) {
            System.out.println("Código de cliente WoodFriend: ");
            String codigoSocio = scanner.nextLine();

            Cliente clienteWoodFriend = new ClienteWoodFriend(nif, nombre, codigoSocio);
            clientes.add(clienteWoodFriend);
            System.out.println("Nuevo cliente introducido!");
        } else {
            System.out.println("Opción no válida");
            return;
        }
    }

    public void listarClientes() {
        System.out.println("----LISTA DE CLIENTES WOODSHOP----");

        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println((i + 1) + ". " + clientes.get(i).getNif() + "|" + clientes.get(i).getNombre() + "|" + clientes.get(i).getTipoCliente());
        }
    }

    public void anadirTicketTienda() {
//Primero elegimos la opción de Tienda donde queremos introducir el ticket que vamos a crear
        System.out.println("Eliga la tienda donde introducir el ticket:");
        for (int i = 0; i < tiendas.size(); i++) {
            System.out.println((i + 1) + ". " + tiendas.get(i).getNombre());
        }

        System.out.print("Seleccione el número de la tienda:");
        int numeroTienda = scanner.nextInt() - 1;
        scanner.nextLine(); //Limpiamos el buffer para futuras elecciones.

        if (numeroTienda < 0 || numeroTienda >= tiendas.size()) {
            System.out.println("Tienda no disponible");
            return;
        }

        Tienda tiendaElegida = tiendas.get(numeroTienda);

//Empezamos crear todos los datos necesarios para la creación del ticket
        System.out.println("CREANDO TICKET NUEVO");

        System.out.print("Número de ticket: ");
        int numeroTicket = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Fecha del ticket (dd/MM/yyyy): ");
        String fechaVenta = scanner.nextLine(); //Primero introducimos la fecha en formato String para luego convertirla en formato LocalDate.
        LocalDate fecha = LocalDate.parse(fechaVenta, DateTimeFormatter.ofPattern("dd/MM/yyyy"));

//Aquí introducimos los datos del cliente que realiza la compra para este ticket

        Cliente clienteNuevo = null;

        System.out.print("La compra ha sido realizada por un cliente registrado? (s/n):  ");
        String confirmacion = scanner.nextLine();

        if (confirmacion.equals("s") || confirmacion.equals("S")) {
            System.out.println("----------------------------------");
            System.out.println("|   LISTA DE CLIENTES WOODSHOP   |");
            System.out.println("----------------------------------");

            if (clientes.isEmpty()) {
                System.out.println("No hay clientes registrados.");
                return;
            }
            for (int i = 0; i < clientes.size(); i++) {
                System.out.println((i + 1) + ". " + clientes.get(i).getNombre() + "|" + clientes.get(i).getTipoCliente());
            }

            System.out.print("Introduzca el número del cliente: ");
            int eleccionCliente = scanner.nextInt();
            scanner.nextLine();

            clienteNuevo = clientes.get(eleccionCliente - 1);
        } else {
            System.out.println("El cliente de esta compra es Anónimo");
        }

//Listamos todos los productos disponibles en la tienda que hemos elegido dentro de un bucle while en caso de querer introducir multiples productos

            System.out.println("Lista de productos en la tienda " + tiendaElegida.getNombre() + ": ");

            List<Producto> productosTienda = tiendaElegida.getProductos();

            if (productosTienda.isEmpty()) {
                System.out.println("No hay productos disponibles en esta tienda.");
                return;
            }

            List<TicketLineas> lineas = new ArrayList<>();
            double totalFinal = 0;

//Creamos un bucle para introducir multiples productos en el ticket

        while(true) {
            for (int i = 0; i < productosTienda.size(); i++) {
                Producto p = productosTienda.get(i);
                System.out.println((i + 1) + ". Producto: " + p.getDescripcion() + " | Stock Disponible: " + p.getStock() + " | Precio por unidad: " + p.getPrecioVenta());
            }


            System.out.println("Seleccione el producto que quiera incluir en el ticket: (Pulse 0 para finalizar y calcular precio final)");

            int seleccion = scanner.nextInt();
            scanner.nextLine();

            if (seleccion == 0) {
                break;
            }

            if (seleccion < 1 || seleccion > productosTienda.size()) {
                System.out.println("Opción no válida");
                continue;
            }

            Producto productoSeleccionado = productosTienda.get(seleccion - 1);

            System.out.print("Cantidad: ");
            int cantidadElegida = scanner.nextInt();
            scanner.nextLine();

            if (cantidadElegida > productoSeleccionado.getStock()) {
                System.out.println("Solamente disponemos de " + productoSeleccionado.getStock() + " unidades disponibles");
                continue;
            }

            double precioTotal = productoSeleccionado.getPrecioVenta() * cantidadElegida;

//Actualizamos la cantidad de Stock de esta tienda
            productoSeleccionado.setStock(productoSeleccionado.getStock() - cantidadElegida);

            System.out.println("Producto añadido al ticket");
            System.out.println("Producto: " + productoSeleccionado.getDescripcion());
            System.out.println("Precio/unidad: " + productoSeleccionado.getPrecioVenta());
            System.out.println("Subtotal: " + precioTotal + "€");
            totalFinal += precioTotal;
            System.out.println("Total Ticket: " + totalFinal + "€");
            System.out.println("\n");



            TicketLineas linea = new TicketLineas(productoSeleccionado, cantidadElegida, (float) precioTotal );
            lineas.add(linea);


        }

        System.out.println("TICKET CREADO CON ÉXITO!");
        System.out.println("Número de ticket: " + numeroTicket);
        System.out.println(("Fecha de compra: " + fecha));
        if (clienteNuevo != null) {
            System.out.println("Cliente: " + clienteNuevo.getNombre());
        } else {
            System.out.println("Cliente: No registrado");
        }
        System.out.println("-------------------");
        System.out.println("|    PRODUCTOS:   |");
        System.out.println("-------------------");

        for(int i=0; i < lineas.size(); i++) {
            System.out.println("-" + lineas.get(i).getProducto().getDescripcion() + " | Precio: " +lineas.get(i).getProducto().getPrecioVenta() + "€ | Cantidad: " + lineas.get(i).getCantidadProducto() + " | Subtotal: " + lineas.get(i).getProducto().getPrecioVenta()*lineas.get(i).getCantidadProducto() + "€");
        }

        System.out.println("Precio Total: " + totalFinal + "€");

//Aplicamos el descuento si el cliente es del tipo Profesional
        if (clienteNuevo instanceof ClienteProfesional) {
            double descuentoCliente = ((ClienteProfesional) clienteNuevo).getDescuento();
            double descuentoAplicado = totalFinal * (descuentoCliente / 100);
            totalFinal = totalFinal - descuentoAplicado;

            //Redondeamos hacia arriba el precio Final de la compra a dos decimales.
            totalFinal = Math.ceil(totalFinal * 100) / 100;
            System.out.println("Se ha aplicado un descuento del " + descuentoCliente + "%");
            System.out.println("Precio con descuento: " + totalFinal + "€");
        }

        Ticket ticketNuevo = new Ticket(numeroTicket, fecha, clienteNuevo, lineas);
        tiendaElegida.anadirTicket(ticketNuevo);
    }

    public void filtrarTickets() {
        System.out.println("Eliga la tienda donde revisar los tickets por fechas:");
        for (int i = 0; i < tiendas.size(); i++) {
            System.out.println((i + 1) + ". " + tiendas.get(i).getNombre());
        }

        System.out.print("Seleccione el número de la tienda:");
        int numeroTienda = scanner.nextInt() - 1;
        scanner.nextLine();

        if (numeroTienda < 0 || numeroTienda >= tiendas.size()) {
            System.out.println("Tienda no disponible");
            return;
        }

        Tienda tiendaElegida = tiendas.get(numeroTienda);
        int ticketsFiltrados = 0;

        if (tiendaElegida.getTickets().isEmpty()) {
            System.out.println("No hay tickets en esta tienda");
            return;
        }

        System.out.print("Elige fecha de inicio: ");
        String fechaInicio = scanner.nextLine();
        LocalDate fecha1 = LocalDate.parse(fechaInicio, DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        System.out.print("Elige fecha final: ");
        String fechaFin = scanner.nextLine();
        LocalDate fecha2 = LocalDate.parse(fechaFin, DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        System.out.println("Tickets filtrados por fechas:");
        System.out.println("----------------------------");
        for (int i = 0; i < tiendaElegida.getTickets().size(); i++) {
            if (tiendaElegida.getTickets().get(i).getFecha().isBefore(fecha1) || tiendaElegida.getTickets().get(i).getFecha().isAfter(fecha2)) {
                System.out.println("No hay tickets entre las fechas seleccionadas");
                System.out.println("----------------------------");
                continue;
            } else {
                System.out.print("Nº Ticket: " + tiendaElegida.getTickets().get(i).getNumeroTicket() + " | " +
                        "Fecha: " + tiendaElegida.getTickets().get(i).getFecha() + " | ");
                if (tiendaElegida.getTickets().get(i).getCliente() == null) {
                    System.out.print("Cliente: Anónimo");
                } else {
                    System.out.print("Cliente: " + tiendaElegida.getTickets().get(i).getCliente().getNombre());
                }

                if (tiendaElegida.getTickets().get(i).getCliente() instanceof ClienteProfesional) {

                    System.out.print(" | Descuento:" + ((ClienteProfesional) tiendaElegida.getTickets().get(i).getCliente()).getDescuento() + "% ");
                } else {
                    System.out.print(" | Descuento: 0%");
                }
//Calculamos el total de los tickets
                double precioTicket = 0;
                for (int t = 0; t < tiendaElegida.getTickets().get(i).getLineas().size(); t++) {
                    precioTicket += tiendaElegida.getTickets().get(i).getLineas().get(t).getSubTotal();
                }
                if (tiendaElegida.getTickets().get(i).getCliente() instanceof ClienteProfesional) {
                    double descuento = ((ClienteProfesional) tiendaElegida.getTickets().get(i).getCliente()).getDescuento();
                    precioTicket = precioTicket * (1 - descuento / 100);
                    precioTicket = Math.ceil(precioTicket * 100) / 100;
                }
                System.out.println(" | Precio Total: " + String.format("%.2f", precioTicket) + "€");
            }
        }
    }

    public static void main(String[] args) {
        AA4_WoodShops woodShops = new AA4_WoodShops();
        woodShops.menuPrincipal();
    }
}