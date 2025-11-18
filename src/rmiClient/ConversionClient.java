package rmiClient;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import rmiService.IConversion;

public class ConversionClient {
    public static void main(String[] args) {
        try {
            // Connexion au registry du serveur
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            // Recherche du service distant
            IConversion conversion = (IConversion) registry.lookup("ConversionService");

            // Test de conversion
            double montantEUR = 500.0;
            System.out.println("Conversion de " + montantEUR + " EUR en TND");

            double montantTND = conversion.convertirMontant(montantEUR);

            System.out.println("Résultat: " + montantEUR + " EUR = " + montantTND + " TND");

        } catch (Exception e) {
            System.err.println("Erreur client: " + e.getMessage());
            e.printStackTrace();
        }
    }
}