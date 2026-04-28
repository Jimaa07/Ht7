import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        BinaryTree<Association<String, String>> tree = new BinaryTree<>();

        // 📌 Leer diccionario.txt
        try (BufferedReader br = new BufferedReader(new FileReader("diccionario.txt"))) {
            String line;

            while ((line = br.readLine()) != null) {
                line = line.replace("(", "").replace(")", "");
                String[] parts = line.split(",");

                String english = parts[0].trim().toLowerCase();
                String spanish = parts[1].trim().toLowerCase();

                tree.insert(new Association<>(english, spanish));
            }

        } catch (IOException e) {
            System.out.println("Error leyendo diccionario");
        }

        // 📌 Mostrar árbol en orden
        System.out.println("Diccionario ordenado:");
        tree.inOrder();

        // 📌 Traducir texto.txt
        try (BufferedReader br = new BufferedReader(new FileReader("texto.txt"))) {
            String line;

            System.out.println("\nTraducción:");

            while ((line = br.readLine()) != null) {
                System.out.println(traducir(line, tree));
            }

        } catch (IOException e) {
            System.out.println("Error leyendo texto");
        }
    }

    public static String traducir(String texto, BinaryTree<Association<String, String>> tree) {
        String[] palabras = texto.split(" ");
        StringBuilder resultado = new StringBuilder();

        for (String palabra : palabras) {
            String limpia = palabra.toLowerCase().replaceAll("[^a-z]", "");

            Association<String, String> buscada = new Association<>(limpia, "");
            Association<String, String> encontrada = tree.search(buscada);

            if (encontrada != null) {
                resultado.append(encontrada.getValue()).append(" ");
            } else {
                resultado.append("*").append(palabra).append("* ");
            }
        }

        return resultado.toString();
    }
}