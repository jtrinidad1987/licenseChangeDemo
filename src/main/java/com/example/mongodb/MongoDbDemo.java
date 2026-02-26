package com.example.mongodb;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.Arrays;
import java.util.List;

/**
 * Sample application using MongoDB Java Driver 4.0.3.
 *
 * This is the last version of the driver released under the Apache 2.0 license.
 * Starting with version 4.1.0, MongoDB relicensed the Java driver under the
 * Server Side Public License (SSPL), which is not considered a permissive
 * open-source license by many organizations.
 */
public class MongoDbDemo {

    private static final String CONNECTION_STRING = "mongodb://localhost:27017";
    private static final String DATABASE_NAME = "license_demo";
    private static final String COLLECTION_NAME = "projects";

    public static void main(String[] args) {
        System.out.println("=== MongoDB License Change Demo ===");
        System.out.println("Using MongoDB Java Driver 4.0.3 (last Apache 2.0 version)");
        System.out.println();

        try (MongoClient mongoClient = MongoClients.create(CONNECTION_STRING)) {
            MongoDatabase database = mongoClient.getDatabase(DATABASE_NAME);
            MongoCollection<Document> collection = database.getCollection(COLLECTION_NAME);

            // Clear existing data
            collection.drop();

            // Insert sample documents
            List<Document> projects = Arrays.asList(
                new Document("name", "MongoDB Java Driver")
                    .append("version", "4.0.3")
                    .append("license", "Apache-2.0")
                    .append("permissive", true),
                new Document("name", "MongoDB Java Driver")
                    .append("version", "4.1.0")
                    .append("license", "SSPL")
                    .append("permissive", false),
                new Document("name", "MongoDB Java Driver")
                    .append("version", "5.0.0")
                    .append("license", "SSPL")
                    .append("permissive", false)
            );

            collection.insertMany(projects);
            System.out.println("Inserted " + projects.size() + " documents.");

            // Query permissive-licensed versions
            System.out.println("\nPermissive-licensed versions:");
            collection.find(new Document("permissive", true))
                .forEach(doc -> System.out.println("  " + doc.getString("name")
                    + " v" + doc.getString("version")
                    + " (" + doc.getString("license") + ")"));

            // Query non-permissive versions
            System.out.println("\nNon-permissive versions:");
            collection.find(new Document("permissive", false))
                .forEach(doc -> System.out.println("  " + doc.getString("name")
                    + " v" + doc.getString("version")
                    + " (" + doc.getString("license") + ")"));

        } catch (Exception e) {
            System.err.println("Could not connect to MongoDB: " + e.getMessage());
            System.err.println("Make sure MongoDB is running on localhost:27017");
        }
    }
}
