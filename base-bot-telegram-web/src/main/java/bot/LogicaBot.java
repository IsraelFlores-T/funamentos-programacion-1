package bot;

// ============================================================
//  LogicaBot.java  ->  LA LOGICA DE TU BOT (ESTE SI ES TUYO)
//
//  Por ahora es un ECO: responde exactamente lo mismo que le
//  escribas. Sirve para comprobar que tu bot ya quedo conectado
//  y respondiendo en Telegram.
//
//  Mas adelante, este metodo responder() es donde va la logica
//  de tu integradora: pedirle los datos a tu API con ClienteApi
//  y armar la respuesta.
// ============================================================
public class LogicaBot {
    private final ClienteApi api = new ClienteApi();
    private String[] nombres = new String[30];
    private double[] precios = new double[30];
    private int[] existencias = new int[30];
    int cantidadProductos = 0;
    int posicionActual = 0;
    int posicionOpcion = 0;
    boolean botActivo = false;
    int indiceVenta = -1;

    public String responder(String mensaje) {
        mensaje = mensaje.trim();

        if (mensaje.equalsIgnoreCase("hola") || mensaje.equalsIgnoreCase("menu")) {
            botActivo = true;
            posicionActual = 0;
            posicionOpcion = 0;
            indiceVenta = -1;
            return menu();
        }

        if (!botActivo) {
            return "";
        }

        if (mensaje.equalsIgnoreCase("cancelar")) {
            posicionActual = 0;
            posicionOpcion = 0;
            indiceVenta = -1;
            return menu();
        }


        if (mensaje.equals("6") && posicionActual == 0) {
            botActivo = false;
            posicionActual = 0;
            posicionOpcion = 0;
            indiceVenta = -1;
            return "¡Hasta luego! Escribe 'hola' o 'menu' cuando quieras volver a usar el menu.";
        }


        if (posicionActual == 1) {
            return nuevo_producto(mensaje);
        }
        if (posicionActual == 3) {
            return buscarProducto(mensaje);
        }
        if (posicionActual == 4) {
            return vender(mensaje);
        }


        if (mensaje.equals("1") && posicionActual == 0) {
            if (cantidadProductos >= 30) {
                return "El inventario ya está lleno (30 productos). Ya no caben más.\n" + menu();
            }
            posicionActual = 1;
            posicionOpcion = 0;
            return "Ingresa el nombre del producto:";
        }
        if (mensaje.equals("2") && posicionActual == 0) {
            return inventario();
        }
        if (mensaje.equals("3") && posicionActual == 0) {
            if (cantidadProductos == 0) {
                return "El inventario está vacío.\n" + menu();
            }
            posicionActual = 3;
            return "Escribe el nombre del producto que quieres buscar:";
        }
        if (mensaje.equals("4") && posicionActual == 0) {
            if (cantidadProductos == 0) {
                return "El inventario está vacío.\n" + menu();
            }
            posicionActual = 4;
            posicionOpcion = 0;
            indiceVenta = -1;
            return "Escribe el nombre del producto que quieres vender:";
        }
        if (mensaje.equals("5") && posicionActual == 0) {
            return reporte();
        }

        return "No te entendi";
    }

    static String menu() {
        return "Bienvenido elige alguna de nuestras opciones\n"+"1: Agregar producto\n"+ "2: Mostrar inventario\n"+ "3: Buscar producto\n"+ "4: Vender\n"+ "5: Reporte\n"+ "6: Salir";
    }

    // opcion numero 1
    private String nuevo_producto(String mensaje) {
        if (posicionOpcion == 0) {
            nombres[cantidadProductos] = mensaje;
            posicionOpcion = 1;
            return "Escribe el precio del producto:";
        } else if (posicionOpcion == 1) {
            double precio = Double.parseDouble(mensaje);
            if (precio <= 0) {
                return "El precio debe ser mayor que 0. Escribe el precio de nuevo:";
            }
            precios[cantidadProductos] = precio;
            posicionOpcion = 2;
            return "Escribe las existencias del producto:";
        } else if (posicionOpcion == 2) {
            int cantidad = Integer.parseInt(mensaje);
            if (cantidad < 0) {
                return "La existencia no puede ser negativa. Escribe de nuevo la cantidad:";
            }
            existencias[cantidadProductos] = cantidad;
            cantidadProductos++;
            posicionActual = 0;
            posicionOpcion = 0;
            return "Producto registrado correctamente.\n" + menu();
        }
        return menu();
    }

    // opcion numero 2
    private String inventario() {
        if (cantidadProductos == 0) {
            return "El inventario está vacío.\n" + menu();
        }
        String texto = "Inventario:\n";
        for (int i = 0; i < cantidadProductos; i++) {
            texto += (i + 1) + ". " + nombres[i] + " - Precio: $" + precios[i] + " - Existencia: " + existencias[i] + "\n";
        }
        return texto + "\n" + menu();
    }

    // opcion numero 3
    private String buscarProducto(String mensaje) {
        posicionActual = 0;
        for (int i = 0; i < cantidadProductos; i++) {
            if (nombres[i].equalsIgnoreCase(mensaje)) {
                return "Producto encontrado:\n"+ "Nombre: " + nombres[i] + "\n"+ "Precio: $" + precios[i] + "\n"+ "Existencia: " + existencias[i] + "\n\n"+ menu();
            }
        }
        return "El producto " + mensaje + " no está registrado.\n" + menu();
    }

    // opcion numero 4
    private String vender(String mensaje) {
        if (posicionOpcion == 0) {
            for (int i = 0; i < cantidadProductos; i++) {
                if (nombres[i].equalsIgnoreCase(mensaje)) {
                    indiceVenta = i;
                    posicionOpcion = 1;
                    return "¿Cuántas piezas se venden?";
                }
            }
            posicionActual = 0;
            posicionOpcion = 0;
            return "El producto " + mensaje + " no está registrado.\n" + menu();
        } else if (posicionOpcion == 1) {
            int cantidad = Integer.parseInt(mensaje);
            if (cantidad <= 0) {
                return "La cantidad debe ser mayor que 0. Escribe cuántas piezas se venden:";
            }
            if (cantidad > existencias[indiceVenta]) {
                int disponibles = existencias[indiceVenta];
                posicionActual = 0;
                posicionOpcion = 0;
                indiceVenta = -1;
                return "La existencia no alcanza. Solo quedan " + disponibles + " piezas.\n\n" + menu();
            }
            existencias[indiceVenta] -= cantidad;
            String nombreVendido = nombres[indiceVenta];
            int restantes = existencias[indiceVenta];

            posicionActual = 0;
            posicionOpcion = 0;
            indiceVenta = -1;

            return "Venta realizada: " + cantidad + " pieza(s) de " + nombreVendido + ". Quedan " + restantes + ".\n\n" + menu();
        }
        return menu();
    }

    // opcion numero 5
    private String reporte() {
        if (cantidadProductos == 0) {
            return "El inventario está vacío.\n" + menu();
        }
        double valorTotal = 0;
        int indiceMasCaro = 0;
        for (int i = 0; i < cantidadProductos; i++) {
            valorTotal += precios[i] * existencias[i];

            if (precios[i] > precios[indiceMasCaro]) {
                indiceMasCaro = i;
            }
        }
        return "Reporte:\n"+ "Valor total del inventario: $" + valorTotal + "\n"+ "Producto más caro: " + nombres[indiceMasCaro] + " ($" + precios[indiceMasCaro] + ")\n\n" + menu();
    }
}
