/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.unicauca.tallermicrokernel.bussines;

import co.unicauca.tallermicrokernel.common.entities.Project;
import co.unicauca.tallermicrokernel.common.interfaces.IReportPlugin;
import co.unicauca.tallermicrokernel.plugin.manager.ReportPluginManager;


/**
 *
 * @author Acer
 */
public class ReportService {
    public String reportService(String reportName) throws Exception {

        ProjectService projects = new ProjectService();
        ReportPluginManager manager = ReportPluginManager.getInstance();
        IReportPlugin plugin = manager.getReportPlugin(reportName);

        if (plugin == null) {
            throw new Exception("No hay un plugin disponible para el formato indicado: " );
        }

        return plugin.generateReport(projects.getAll());

    }
    
}
