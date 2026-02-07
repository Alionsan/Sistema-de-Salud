import java.io.*;
import java.util.ArrayList;

public class ControladorInstrumentos {

    //lista para almacenar los instrumentos en memoria
    private ArrayList<Instrumento> listaInstrumentos;

    public ControladorInstrumentos() {
        this.listaInstrumentos = new ArrayList<>();
    }

    //agrega un nuevo instrumento a la lista
    public void agregarInstrumento(Instrumento nuevo) {
        listaInstrumentos.add(nuevo);
        System.out.println("Instrumento guardado");
    }

    //busca un instrumento por su clave unica
    public Instrumento buscarPorClave(String clave) {
        for (Instrumento inst : listaInstrumentos) {
            if (inst.getClave().equals(clave)) return inst;
        }
        return null;
    }

    //elimina un instrumento si existe la clave
    public boolean eliminarPorClave(String clave) {
        Instrumento borrar = buscarPorClave(clave);
        if (borrar != null) {
            listaInstrumentos.remove(borrar);
            System.out.println("Eliminado correctamente");
            return true;
        }
        System.out.println("Clave no encontrada");
        return false;
    }

    //muestra todos los registros actuales
    public void mostrarTodos() {
        if (listaInstrumentos.isEmpty()) {
            System.out.println("Lista vacía");
            return;
        }
        System.out.println("Listado de instrumentos:");
        for (Instrumento i : listaInstrumentos) {
            System.out.println(i.getClave() + " - " + i.getNombre() + " (" + i.getAutores() + ")");
        }
    }

    //busqueda parcial por nombre de autor
    public void buscarPorAutor(String autor) {
        System.out.println("Resultados para autor: " + autor);
        boolean found = false;
        for (Instrumento i : listaInstrumentos) {
            if (i.getAutores().toLowerCase().contains(autor.toLowerCase())) {
                System.out.println("* " + i.getNombre());
                found = true;
            }
        }
        if (!found) System.out.println("Sin coincidencias");
    }

    public void buscarPorTipo(Instrumento.Tipo tipo) {
        System.out.println("Resultados para tipo: " + tipo);
        for (Instrumento i : listaInstrumentos) {
            if (i.getTipo() == tipo) System.out.println("* " + i.getNombre());
        }
    }

    public void buscarPorForma(Instrumento.Forma forma) {
        System.out.println("Resultados para forma: " + forma);
        for (Instrumento i : listaInstrumentos) {
            if (i.getForma() == forma) System.out.println("* " + i.getNombre());
        }
    }

    //busca por condicion incluyendo la opcion AMBOS
    public void buscarPorCondicion(Instrumento.Condicion cond) {
        System.out.println("Resultados para condición: " + cond);
        for (Instrumento i : listaInstrumentos) {
            if (i.getCondicion() == cond || i.getCondicion() == Instrumento.Condicion.AMBOS) {
                System.out.println("* " + i.getNombre());
            }
        }
    }

    //filtra instrumentos segun esten validados o no
    public void buscarPorEstadoValidacion(boolean validado) {
        String estado;
        if (validado) {
            estado = "VALIDADOS";
        } else {
            estado = "NO VALIDADOS";
        }

        System.out.println("Resultados estado: " + estado);
        for (Instrumento i : listaInstrumentos) {
            if (i.isValidado() == validado) {
                System.out.println("* " + i.getNombre() + " [Cita: " + i.getCita() + "]");
            }
        }
    }

    //busqueda combinada de condicion y validacion
    public void buscarValidadoPorCondicion(Instrumento.Condicion cond, boolean validado) {
        System.out.println("Búsqueda condición (" + cond + " y validado: " + validado + ")");
        for (Instrumento i : listaInstrumentos) {
            boolean condMatch = (i.getCondicion() == cond || i.getCondicion() == Instrumento.Condicion.AMBOS);
            if (condMatch && i.isValidado() == validado) {
                System.out.println("* " + i.getNombre());
            }
        }
    }

    //metodo de ordenamiento por clave
    public void ordenarPorClave() {
        int n = listaInstrumentos.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (listaInstrumentos.get(j).getClave().compareTo(listaInstrumentos.get(j + 1).getClave()) > 0) {
                    intercambiar(j, j + 1);
                }
            }
        }
        System.out.println("Lista ordenada por clave");
        mostrarTodos();
    }

    //metodo de ordenamiento por autor
    public void ordenarPorAutor() {
        int n = listaInstrumentos.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (listaInstrumentos.get(j).getAutores().compareToIgnoreCase(listaInstrumentos.get(j + 1).getAutores()) > 0) {
                    intercambiar(j, j + 1);
                }
            }
        }
        System.out.println("Lista ordenada por autor");
        mostrarTodos();
    }

    //metodo auxiliar para intercambiar elementos
    private void intercambiar(int i, int j) {
        Instrumento temp = listaInstrumentos.get(i);
        listaInstrumentos.set(i, listaInstrumentos.get(j));
        listaInstrumentos.set(j, temp);
    }

    //guarda la lista en un archivo CSV
    public void guardarEnArchivo(String archivo) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(archivo))) {
            for (Instrumento i : listaInstrumentos) {
                writer.println(i.getClave() + "," + i.getNombre() + "," + i.getForma() + "," +
                        i.getTipo() + "," + i.getCondicion() + "," + i.getAutores() + "," +
                        i.isValidado() + "," + i.getCita());
            }
            System.out.println("Guardado exitoso");
        } catch (IOException e) {
            System.out.println("Error al guardar " + e.getMessage());
        }
    }

    //carga datos desde el archivo CSV
    public void cargarDesdeArchivo(String archivo) {
        listaInstrumentos.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] d = linea.split(",");
                Instrumento nuevo = new Instrumento(d[0], d[1],
                        Instrumento.Forma.valueOf(d[2]),
                        Instrumento.Tipo.valueOf(d[3]),
                        Instrumento.Condicion.valueOf(d[4]),
                        d[5], Boolean.parseBoolean(d[6]), d[7]);
                listaInstrumentos.add(nuevo);
            }
            System.out.println("Datos cargados");
        } catch (IOException e) {
            System.out.println("No se encontró archivo guardado");
        }
    }
}