public class Instrumento {

    //CLASE PARA ENUM, SETTERS Y GETTERS

    public enum Forma { CUESTIONARIO, ESCALA, TEST }
    public enum Tipo { IDENTIFICAR, MANEJAR }
    public enum Condicion { ANSIEDAD, ESTRES, AMBOS }

    private String clave;
    private String nombre;
    private Forma forma;
    private Tipo tipo;
    private Condicion condicion;
    private String autores;
    private boolean validado;
    private String cita;

    public Instrumento(String clave, String nombre, Forma forma, Tipo tipo,
                       Condicion condicion, String autores, boolean validado, String cita) {
        this.clave = clave;
        this.nombre = nombre;
        this.forma = forma;
        this.tipo = tipo;
        this.condicion = condicion;
        this.autores = autores;
        this.validado = validado;
        this.cita = cita;
    }

    public String getClave() { return clave; }
    public String getNombre() { return nombre; }
    public Forma getForma() { return forma; }
    public Tipo getTipo() { return tipo; }
    public Condicion getCondicion() { return condicion; }
    public String getAutores() { return autores; }
    public boolean isValidado() { return validado; }
    public String getCita() { return cita; }
}