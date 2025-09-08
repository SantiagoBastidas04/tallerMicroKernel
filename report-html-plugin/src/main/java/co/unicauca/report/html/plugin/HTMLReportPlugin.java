/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.unicauca.report.html.plugin;

import co.unicauca.tallermicrokernel.common.entities.Project;
import co.unicauca.tallermicrokernel.common.interfaces.IReportPlugin;
import java.util.List;

/**
 *
 * @author Acer
 */
public class HTMLReportPlugin implements IReportPlugin {

    @Override
    public String generateReport(List<Project> data) {
        StringBuilder html = new StringBuilder();

        html.append("<!DOCTYPE html>\n");
        html.append("<html lang=\"es\">\n");
        html.append("<head>\n");
        html.append("    <title>Reporte de Proyectos de Grado</title>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("    <h1>Reporte de Proyectos de Grado</h1>\n");
        html.append("    <table border=\"1\">\n");
        html.append("        <thead>\n");
        html.append("            <tr>\n");
        html.append("                <th>ID</th>\n");
        html.append("                <th>Nombre del Proyecto</th>\n");
        html.append("                <th>Fecha aprobacion formato A</th>\n");
        html.append("                <th>Estudiante(s)</th>\n");
        html.append("                <th>Profesor</th>\n");
        html.append("                <th>Tipo</th>\n");
        html.append("                <th>Programa</th>\n");
        html.append("            </tr>\n");
        html.append("        </thead>\n");
        html.append("        <tbody>\n");

        for (Project p : data) {
            html.append("            <tr>\n");
            html.append("                <td>").append(p.getId()).append("</td>\n");
            html.append("                <td>").append(p.getNombreProyecto()).append("</td>\n");
            html.append("                <td>").append(p.getFechaAprobacion()).append("</td>\n");
            html.append("                <td>").append(p.getNombreEstudiante()).append("</td>\n");
            html.append("                <td>").append(p.getNombreProfesor()).append("</td>\n");
            html.append("                <td>").append(p.getTipoProyecto()).append("</td>\n");
            html.append("                <td>").append(p.getPrograma()).append("</td>\n");
            html.append("            </tr>\n");
        }

        html.append("        </tbody>\n");
        html.append("    </table>\n");
        html.append("</body>\n");
        html.append("</html>\n");

        return html.toString();
    }
}
