package co.unicauca.tallermicrokernel.presentation;
import co.unicauca.tallermicrokernel.bussines.ProjectService;
import co.unicauca.tallermicrokernel.bussines.ReportService;
import co.unicauca.tallermicrokernel.common.entities.Project;

import java.util.List;
import java.util.Scanner;

public class Console {

    private ReportService reportService;
    private ProjectService projectService;
    private Scanner scanner;

    public Console() {
        reportService = new ReportService();
        scanner = new Scanner(System.in);
    }

    public void start() throws Exception {

        int option;

        System.out.println("Aplicacion de Reportes de Proyectos");

        do {
            System.out.println();
            System.out.println("1. Generar reporte en HTML.");
            System.out.println("2. Generar reporte en JSON.");
            System.out.println("3. Salir.");

            option = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (option) {
                case 1:
                    String html = reportService.reportService("ht");
                    System.out.println(html);
                    break;
                case 2:
                    String json = reportService.reportService("js");
                    System.out.println(json);
                    break;
            }

        } while (option != 3);

        System.out.println("Aplicación terminada");
    }

    
}