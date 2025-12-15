package org.example.persistencia;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class ConexionMongo {
    // Cambia estos valores por los tuyos
    private static final String CONNECTION_STRING =
            "mongodb+srv://ssalava_db_user:eBqgtmfyOvz4dsrv@cluster0.oiifxkq.mongodb.net/?retryWrites=true&w=majority";
    private static final String DATABASE_NAME = "DevRentalDB";

    private static MongoClient mongoClient;
    private static MongoDatabase database;

    // Constructor privado
    private ConexionMongo() {}

    public static synchronized MongoDatabase getDatabase() {
        if (database == null) {
            try {
                mongoClient = MongoClients.create(CONNECTION_STRING);
                database = mongoClient.getDatabase(DATABASE_NAME);

                System.out.println("Conexion a MongoDB Atlas establecida");
                System.out.println("Base de datos: " + DATABASE_NAME);

            } catch (Exception e) {
                System.err.println("Error al conectar con MongoDB: " + e.getMessage());
                throw new RuntimeException("Error de conexion a MongoDB", e);
            }
        }
        return database;
    }

    public static void cerrarConexion() {
        if (mongoClient != null) {
            mongoClient.close();
            System.out.println("Conexion cerrada");
        }
    }

    // Metodo para probar la conexion
    public static boolean probarConexion() {
        try {
            MongoDatabase db = getDatabase();
            db.runCommand(new Document("ping", 1));
            System.out.println("Ping exitoso a MongoDB");
            return true;
        } catch (Exception e) {
            System.err.println("Error en ping: " + e.getMessage());
            return false;
        }
    }
}