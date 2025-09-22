package einstein;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.ArrayList;
import java.util.List;
import jakarta.annotation.PostConstruct;

@Path("/app")
public class AppResource {

    private static final int NUM_ELEMENTS = 10_000_000;
    private static final String DATA_STRING = "quarkus-performance-test";
    private List<String> dataList;

    @PostConstruct
    void init() {
        System.out.println("Iniciando e preenchendo a lista na memoria...");
        this.dataList = new ArrayList<>(NUM_ELEMENTS);
        for (int i = 0; i < NUM_ELEMENTS; i++) {
            this.dataList.add(DATA_STRING + i);
        }
        System.out.println("Lista preenchida. Numero de elementos: " + dataList.size());
    }

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String status() {
        return "App rodando! Memoria ocupada pela lista: " + (dataList.size() * DATA_STRING.getBytes().length) + " bytes (aprox)";
    }
}