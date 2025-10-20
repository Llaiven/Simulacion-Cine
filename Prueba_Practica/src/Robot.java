public class Robot {
    private int codigo;
    private String nombre;
    private String faccion;
    private int poder;
    private String funcion;

    public Robot(int codigo, String nombre, String faccion, int poder, String funcion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.faccion = faccion;
        this.poder = poder;
        this.funcion = funcion;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFaccion() {
        return faccion;
    }

    public void setFaccion(String faccion) {
        this.faccion = faccion;
    }

    public int getPoder() {
        return poder;
    }

    public void setPoder(int poder) {
        this.poder = poder;
    }

    public String getFuncion() {
        return funcion;
    }

    public void setFuncion(String funcion) {
        this.funcion = funcion;
    }

    public Robot() {
        this.codigo = 95;
        this.nombre = "Flash";
        this.faccion = "Desepticon";
        this.poder = 15;
        this.funcion = "Espionaje";
    }

    @Override
    public String toString() {
        return "Robot{" +
                "codigo=" + codigo +
                ", nombre='" + nombre + '\'' +
                ", faccion='" + faccion + '\'' +
                ", poder=" + poder +
                ", funcion='" + funcion + '\'' +
                '}'+ "\n";
    }
}
