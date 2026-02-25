package co.edu.uniquindio.poo.cafeteriauqfx.model;

public class Docente extends Cliente{
    private String facultad;
    private String materia;

    public Docente(String nombre, int edad, String id, String direccion, String facultad, String materia) {
        super(nombre, edad, id, direccion);
        this.facultad = facultad;
        this.materia = materia;
    }

    public String getFacultad() {
        return facultad;
    }

    public void setFacultad(String facultad) {
        this.facultad = facultad;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }
}
