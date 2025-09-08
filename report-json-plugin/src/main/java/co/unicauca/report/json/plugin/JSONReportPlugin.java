package co.unicauca.report.json.plugin;


import co.unicauca.tallermicrokernel.common.entities.Project;
import co.unicauca.tallermicrokernel.common.interfaces.IReportPlugin;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.List;

public class JSONReportPlugin implements IReportPlugin {

    @Override
    public String generateReport(List<Project> data) {
        JsonArray jsonArray = new JsonArray();

        for (Project p : data) {
            JsonObject obj = new JsonObject();
            obj.addProperty("id", p.getId());
            obj.addProperty("nombre", p.getNombreProyecto());
            obj.addProperty("fechaFormatoA", p.getFechaAprobacion());
            obj.addProperty("estudiante", p.getNombreEstudiante()); // 
            obj.addProperty("profesor", p.getNombreProfesor());
            obj.addProperty("tipo", p.getTipoProyecto());
            obj.addProperty("programa", p.getPrograma());

            jsonArray.add(obj);
        }

        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        return gson.toJson(jsonArray);
    }
} 