package org.example.persistencia;

import org.example.modelo.Alquiler;
import org.example.modelo.Cliente;
import org.example.modelo.Vehiculo;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

public class GestorAlquileresMongo {
    private MongoCollection<Document> collection;

    public GestorAlquileresMongo() {
        MongoDatabase database = ConexionMongo.getDatabase();
        this.collection = database.getCollection("alquileres");
    }

    public void guardarAlquiler(Alquiler alquiler) {
        try {
            Document docAlquiler = convertirAlquilerADocument(alquiler);
            collection.insertOne(docAlquiler);
            System.out.println("✅ Alquiler guardado en MongoDB: " + alquiler.getId());
        } catch (Exception e) {
            System.err.println("❌ Error al guardar alquiler: " + e.getMessage());
        }
    }

    private Document convertirAlquilerADocument(Alquiler alquiler) {
        Document doc = new Document();
        doc.append("_id", alquiler.getId());
        doc.append("fechaRegistro", java.time.LocalDateTime.now().toString());

        // Información del cliente
        Cliente cliente = alquiler.getCliente();
        Document docCliente = new Document();
        docCliente.append("cedula", cliente.getCedula());
        docCliente.append("nombre", cliente.getNombre());
        docCliente.append("telefono", cliente.getTelefono());
        docCliente.append("email", cliente.getEmail());
        docCliente.append("licencia", cliente.getLicenciaConducir());
        doc.append("cliente", docCliente);

        // Información del vehículo
        Vehiculo vehiculo = alquiler.getVehiculo();
        Document docVehiculo = new Document();
        docVehiculo.append("placa", vehiculo.getPlaca());
        docVehiculo.append("marca", vehiculo.getMarca());
        docVehiculo.append("modelo", vehiculo.getModelo());
        docVehiculo.append("anio", vehiculo.getAnio());
        docVehiculo.append("tipo", vehiculo.getClass().getSimpleName());
        doc.append("vehiculo", docVehiculo);

        // Información del alquiler
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        doc.append("fechaInicio", alquiler.getFechaInicio().format(formatter));
        doc.append("fechaFin", alquiler.getFechaFin().format(formatter));
        doc.append("dias", alquiler.getDias());
        doc.append("costoTotal", alquiler.getCostoTotal());
        doc.append("activo", alquiler.isActivo());

        return doc;
    }

    public List<Document> obtenerTodosAlquileres() {
        List<Document> alquileres = new ArrayList<>();
        collection.find().forEach(alquileres::add);
        return alquileres;
    }

    public Document buscarAlquilerPorId(String id) {
        return collection.find(eq("_id", id)).first();
    }

    public long contarAlquileres() {
        return collection.countDocuments();
    }
}