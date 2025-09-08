/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.unicauca.tallermicrokernel.bussines;

import co.unicauca.tallermicrokernel.common.entities.Project;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Acer
 */
public class ProjectService {

    public List<Project> getAll() {

        List<Project> Projects = new ArrayList<>();

        Project projectOne = new Project(
                "P001",
                "Sistema de gestion academica",
                "2025/03/15",
                "Laura Martinez",
                "Dr. Juan Perez",
                "Trabajo de Investigacion",
                "Ingenieria de Sistemas"
        );

        Project projectTwo = new Project(
                "P002",
                "Estudio sobre energias renovables",
                "2025/04/10",
                "Carlos Ramirez",
                "Ing. Sofia Gomez",
                "Practica Profesional",
                "Ingenieria Ambiental"
        );

        Project projectThree = new Project(
                "P003",
                "Plataforma de e-commerce",
                "2025/05/01",
                "Estudiante 1 : Maria Fernandez "
                + "Estudiante 2 : Santiago Bastidas",
                "MSc. Andres Lopez",
                "Trabajo de investigacion",
                "Ingenieria Electronica"
        );

        Projects.add(projectOne);
        Projects.add(projectTwo);
        Projects.add(projectThree);

        return Projects;
    }

}
