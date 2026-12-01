public static void main(String[] args) {
        int[] numeros = {5, 12, 7, 20, 33, 8, 15, 27, 40, 3};

        System.out.println("Arreglo original:");
        mostrararreglo(numeros);

        invertir(numeros);

        System.out.println("Arreglo invertido:");
        mostrararreglo(numeros);

        int resultado1 = buscar(numeros, 20);
        System.out.println("El 20 quedo en la posicion " + resultado1);

        int resultado2 = buscar(numeros, 99);
        System.out.println("El 99 no esta en el arreglo (" + resultado2 + ")");
    }

    public static void mostrararreglo(int[] datos) {
        for (int i = 0; i < 10; i++) {
            System.out.print(datos[i] + " ");
        }
        System.out.println();
    }

    public static void invertir(int[] datos) {
        int fin = 9;
        for (int i = 0; i < 5; i++) {
            int respaldo = datos[i];
            datos[i] = datos[fin];
            datos[fin] = respaldo;
            fin--;
        }
    }

    public static int buscar(int[] datos, int buscado) {
        int posicion = -1;
        for (int i = 0; i < 10; i++) {
            if (datos[i] == buscado) {
                posicion = i + 1;
            }
        }
        return posicion;
    }