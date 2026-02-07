import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static ControladorInstrumentos gestor = new ControladorInstrumentos();

    public static void main(String[] args) {
        //cargar datos
        gestor.cargarDesdeArchivo("datos_apa.csv");
        int opcion = 0;

        //menu
        do {
            System.out.println("\nSistema APA");
            System.out.println("1. Registrar instrumento");
            System.out.println("2. Mostrar todos");
            System.out.println("3. Eliminar por clave");
            System.out.println("4. Buscar");
            System.out.println("5. Ordenar");
            System.out.println("6. Guardar y Salir");
            System.out.print("Opción: ");

            try { opcion = Integer.parseInt(scanner.nextLine()); }
            catch (NumberFormatException e) { continue; }

            switch (opcion) {
                case 1: registrarInstrumento(); break;
                case 2: gestor.mostrarTodos(); break;
                case 3:
                    System.out.print("Clave a eliminar: ");
                    gestor.eliminarPorClave(scanner.nextLine());
                    break;
                case 4: menuBusquedas(); break;
                case 5: menuOrdenamiento(); break;
                case 6:
                    gestor.guardarEnArchivo("datos_apa.csv");
                    break;
            }
        } while (opcion != 6);
    }

    //menu para las opciones de busqueda
    private static void menuBusquedas() {
        System.out.println("\nOpciones de Búsqueda");
        System.out.println("1. Por Autor");
        System.out.println("2. Por Tipo");
        System.out.println("3. Por Forma");
        System.out.println("4. Por Condición");
        System.out.println("5. Por Estado de Validación");
        System.out.println("6. Avanzada (Condición + Validado)");
        System.out.print("Seleccione: ");

        int op = Integer.parseInt(scanner.nextLine());
        switch(op) {
            case 1:
                System.out.print("Ingrese Autor: ");
                gestor.buscarPorAutor(scanner.nextLine());
                break;
            case 2:
                System.out.println("1. Identificar");
                System.out.println("2. Manejar");
                int t = Integer.parseInt(scanner.nextLine());

                if (t == 1) {
                    gestor.buscarPorTipo(Instrumento.Tipo.IDENTIFICAR);
                } else {
                    gestor.buscarPorTipo(Instrumento.Tipo.MANEJAR);
                }
                break;
            case 3:
                System.out.println("1. Cuestionario");
                System.out.println("2. Escala");
                System.out.println("3. Test");
                int f = Integer.parseInt(scanner.nextLine());

                Instrumento.Forma forma = Instrumento.Forma.CUESTIONARIO;
                if(f == 2) forma = Instrumento.Forma.ESCALA;
                if(f == 3) forma = Instrumento.Forma.TEST;
                gestor.buscarPorForma(forma);
                break;
            case 4:
                System.out.println("1. Ansiedad");
                System.out.println("2. Estrés");
                int c = Integer.parseInt(scanner.nextLine());

                if (c == 1) {
                    gestor.buscarPorCondicion(Instrumento.Condicion.ANSIEDAD);
                } else {
                    gestor.buscarPorCondicion(Instrumento.Condicion.ESTRES);
                }
                break;
            case 5:
                System.out.println("1. Ver Validados");
                System.out.println("2. Ver No validados");
                int valOp = Integer.parseInt(scanner.nextLine());

                boolean buscarValidados = false;
                if (valOp == 1) {
                    buscarValidados = true;
                }
                gestor.buscarPorEstadoValidacion(buscarValidados);
                break;
            case 6:
                System.out.println("Condición: 1. Ansiedad, 2. Estrés");
                int ca = Integer.parseInt(scanner.nextLine());
                Instrumento.Condicion cond = Instrumento.Condicion.ESTRES;
                if (ca == 1) {
                    cond = Instrumento.Condicion.ANSIEDAD;
                }

                System.out.print("Validado? (si/no): ");
                String resp = scanner.nextLine();
                boolean esValidado = false;
                if (resp.equalsIgnoreCase("si")) {
                    esValidado = true;
                }
                gestor.buscarValidadoPorCondicion(cond, esValidado);
                break;
        }
    }

    //menu para opciones de ordenamiento
    private static void menuOrdenamiento() {
        System.out.println("\nCriterio de Ordenamiento");
        System.out.println("1. Por Clave");
        System.out.println("2. Por Autor");
        int op = Integer.parseInt(scanner.nextLine());

        if (op == 1) gestor.ordenarPorClave();
        else if (op == 2) gestor.ordenarPorAutor();
    }

    //metodo para pedir datos al usuario y crear el objeto
    private static void registrarInstrumento() {
        System.out.println("\nNuevo Registro");
        System.out.print("Clave: ");
        String clave = scanner.nextLine();

        if(gestor.buscarPorClave(clave) != null) {
            System.out.println("Error, clave duplicada");
            return;
        }

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Autores: ");
        String autores = scanner.nextLine();

        System.out.println("Forma:");
        System.out.println("1. Cuestionario");
        System.out.println("2. Escala");
        System.out.println("3. Test");
        int opF = Integer.parseInt(scanner.nextLine());
        
        //logica para asignar la forma correcta
        Instrumento.Forma forma = Instrumento.Forma.CUESTIONARIO;
        if(opF == 2) forma = Instrumento.Forma.ESCALA;
        if(opF == 3) forma = Instrumento.Forma.TEST;

        System.out.println("Tipo:");
        System.out.println("1. Identificar");
        System.out.println("2. Manejar");
        int opT = Integer.parseInt(scanner.nextLine());
        Instrumento.Tipo tipo = Instrumento.Tipo.MANEJAR;
        if (opT == 1) {
            tipo = Instrumento.Tipo.IDENTIFICAR;
        }

        System.out.println("Condición:");
        System.out.println("1. Ansiedad");
        System.out.println("2. Estrés");
        System.out.println("3. Ambos");
        int opC = Integer.parseInt(scanner.nextLine());
        Instrumento.Condicion cond = Instrumento.Condicion.AMBOS;
        if(opC == 1) cond = Instrumento.Condicion.ANSIEDAD;
        if(opC == 2) cond = Instrumento.Condicion.ESTRES;

        System.out.print("Validado? (si/no): ");
        boolean validado = false;
        if (scanner.nextLine().equalsIgnoreCase("si")) {
            validado = true;
        }

        System.out.print("Cita: ");
        String cita = scanner.nextLine();

        gestor.agregarInstrumento(new Instrumento(clave, nombre, forma, tipo, cond, autores, validado, cita));
    }
}