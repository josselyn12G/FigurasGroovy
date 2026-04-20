package com.figuras.app;

import groovy.lang.GroovyClassLoader;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Clase principal que utiliza reflexión y Groovy
// para cargar figuras Java y dinámicas en tiempo de ejecución
@Service
public class FiguraService {

    public List<FiguraResultado> ejecutar() {

        List<FiguraResultado> resultados = new ArrayList<>();

        // Lista de clases Java disponibles
        List<String> clasesJava = new ArrayList<>();
        clasesJava.add("com.figuras.app.Cuadrado");
        clasesJava.add("com.figuras.app.Circulo");
        clasesJava.add("com.figuras.app.Triangulo");

        try {

            // Encabezado de tabla
            System.out.printf("%-15s %-15s %-15s %-15s%n", "TIPO", "FIGURA", "PERÍMETRO", "ÁREA");
            System.out.println("--------------------------------------------------------------");

            // ─────────────── JAVA NATIVO ───────────────
            for (String nombreClase : clasesJava) {

                Class<?> clazz = Class.forName(nombreClase);

                Figura fg = (Figura) clazz.getDeclaredConstructor().newInstance();

                fg.setDefaultParams();

                Long perimetro = fg.perimetro();
                Long area = fg.area();

                System.out.printf(
                        "%-15s %-15s %-15d %-15d%n",
                        "Java",
                        clazz.getSimpleName(),
                        perimetro,
                        area
                );

                resultados.add(new FiguraResultado("Java", clazz.getSimpleName(), perimetro, area));
            }

            // ─────────────── GROOVY LOCAL ───────────────
            File carpeta = new File("scripts");

            if (!carpeta.exists() || !carpeta.isDirectory()) {
                System.out.println("No existe la carpeta scripts");
            } else {

                File[] archivos = carpeta.listFiles();

                if (archivos != null) {

                    GroovyClassLoader loader = new GroovyClassLoader();

                    for (File archivo : archivos) {

                        if (archivo.getName().endsWith(".groovy")) {

                            Class<?> clazz = loader.parseClass(archivo);

                            Figura fg = (Figura) clazz.getDeclaredConstructor().newInstance();

                            fg.setDefaultParams();

                            Long perimetro = fg.perimetro();
                            Long area = fg.area();

                            System.out.printf(
                                    "%-15s %-15s %-15d %-15d%n",
                                    "Groovy",
                                    clazz.getSimpleName(),
                                    perimetro,
                                    area
                            );

                            resultados.add(new FiguraResultado("Groovy", clazz.getSimpleName(), perimetro, area));
                        }
                    }
                }
            }

            // ─────────────── API EXTERNA (RAILWAY) ───────────────
            System.out.println("\nCARGANDO FIGURAS DESDE API...\n");

            String urlApi = "http://localhost:8080/api/figuras";

            String json = consumirAPI(urlApi);

            JSONArray array = new JSONArray(json);

            GroovyClassLoader loaderApi = new GroovyClassLoader();

            for (int i = 0; i < array.length(); i++) {

                JSONObject obj = array.getJSONObject(i);

                String codigo = obj.getString("codigo");

                Class<?> clazz = loaderApi.parseClass(codigo);

                Figura fg = (Figura) clazz.getDeclaredConstructor().newInstance();

                fg.setDefaultParams();

                Long perimetro = fg.perimetro();
                Long area = fg.area();

                System.out.printf(
                        "%-15s %-15s %-15d %-15d%n",
                        "API",
                        clazz.getSimpleName(),
                        perimetro,
                        area
                );

                resultados.add(new FiguraResultado("API", clazz.getSimpleName(), perimetro, area));
            }

        } catch (Exception e) {
            System.out.println("Error en ejecución: " + e.getMessage());
        }

        return resultados;
    }

    // Método para consumir API REST
    public static String consumirAPI(String urlStr) throws Exception {

        URL url = new URL(urlStr);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("GET");

        Scanner sc = new Scanner(conn.getInputStream());

        StringBuilder sb = new StringBuilder();

        while (sc.hasNext()) {
            sb.append(sc.nextLine());
        }

        sc.close();

        return sb.toString();
    }
}