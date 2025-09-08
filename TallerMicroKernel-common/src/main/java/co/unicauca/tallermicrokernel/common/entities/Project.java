/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.unicauca.tallermicrokernel.common.entities;

/**
 *
 * @author Acer
 */
public class Project {
    private String id;
    private String nombreProyecto;
    private String fechaAprobacion;
    private String nombreEstudiante;
    private String nombreProfesor;
    private String tipoProyecto;
    private String Programa;
    public Project(){}
    public Project(String id, String nombreProyecto, String fechaAprobacion, String nombreEstudiante, String nombreProfesor, String tipoProyecto, String Programa) {
        this.id = id;
        this.nombreProyecto = nombreProyecto;
        this.fechaAprobacion = fechaAprobacion;
        this.nombreEstudiante = nombreEstudiante;
        this.nombreProfesor = nombreProfesor;
        this.tipoProyecto = tipoProyecto;
        this.Programa = Programa;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombreProyecto() {
        return nombreProyecto;
    }

    public void setNombreProyecto(String nombreProyecto) {
        this.nombreProyecto = nombreProyecto;
    }

    public String getFechaAprobacion() {
        return fechaAprobacion;
    }

    public void setFechaAprobacion(String fechaAprobacion) {
        this.fechaAprobacion = fechaAprobacion;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public String getNombreProfesor() {
        return nombreProfesor;
    }

    public void setNombreProfesor(String nombreProfesor) {
        this.nombreProfesor = nombreProfesor;
    }

    public String getTipoProyecto() {
        return tipoProyecto;
    }

    public void setTipoProyecto(String tipoProyecto) {
        this.tipoProyecto = tipoProyecto;
    }

    public String getPrograma() {
        return Programa;
    }

    public void setPrograma(String Programa) {
        this.Programa = Programa;
    }
    
    
    
    
    
}
