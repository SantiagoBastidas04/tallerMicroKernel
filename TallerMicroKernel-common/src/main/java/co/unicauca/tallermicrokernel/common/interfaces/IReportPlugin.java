/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package co.unicauca.tallermicrokernel.common.interfaces;

import co.unicauca.tallermicrokernel.common.entities.Project;
import java.util.List;

/**
 *
 * @author Acer
 */
public interface IReportPlugin {
     String generateReport(List<Project> data);
}
