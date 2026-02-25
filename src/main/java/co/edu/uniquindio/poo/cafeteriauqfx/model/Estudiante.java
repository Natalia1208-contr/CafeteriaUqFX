package co.edu.uniquindio.poo.cafeteriauqfx.model;

public class Estudiante extends Cliente{
    private String programa;
    private String facultad;

    public Estudiante(String nombre, int edad, String id, String direccion, String programa, String facultad) {
        super(nombre, edad, id, direccion);
        this.programa = programa;
        this.facultad = facultad;
    }

    public String getPrograma() {
        return programa;
    }

    public void setPrograma(String programa) {
        this.programa = programa;
    }

    public String getFacultad() {
        return facultad;
    }

    public void setFacultad(String facultad) {
        this.facultad = facultad;
    }
}
