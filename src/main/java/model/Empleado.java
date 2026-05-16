package model;

/*
 * Clase modelo que representa la entidad Empleado
 * Equivalente a la tabla "empleados" en PostgreSQL
 */
public class Empleado {

    private int id;
    private String nombre;
    private String email;
    private String rol;
    private String departamento;

    // Constructor vacío
    public Empleado() {}

    // Getters y Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
}
