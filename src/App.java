import java.util.ArrayList;
import java.util.HashMap;

public class App {
    public static void main(String[] args) throws Exception {
        HashMap<String, String> diccionario = new HashMap<>();
        diccionario.put("caliente", "hot");
        diccionario.put("rojo", "red");
        diccionario.put("ardiente", "hot");
        diccionario.put("verde", "green");
        diccionario.put("agujetas", "stiff");
        diccionario.put("abrasador", "hot");
        diccionario.put("hierro", "iron");
        diccionario.put("grande", "big");

        boolean salir = false;
        while (!salir) {
            String palabraBuscar = System.console().readLine("Introduzca una palabra y le daré los sinónimos: ");
            if (palabraBuscar.equals("salir")) {
                salir = true;
            }

            if (!salir) {
                boolean encontrado = false;
                ArrayList<String> sinonimos = new ArrayList<>();

                if (!diccionario.containsKey(palabraBuscar)) {
                    String respuesta = System.console()
                            .readLine("No conozco esa palabra ¿quiere añadirla al diccionario? (s/n): ");
                    if (respuesta.equals("s")) {
                        String anadirEng = System.console().readLine("Introduzca la traducción de %s en inglés: ",
                                palabraBuscar);
                        diccionario.put(palabraBuscar, anadirEng);
                        System.out.println("Gracias por enseñarme nuevos sinónimos");
                    }
                } else {
                    String significado = diccionario.get(palabraBuscar);

                    for (String palabra : diccionario.keySet()) {
                        if (diccionario.get(palabra).equals(significado)) {
                            encontrado = true;
                            if (!palabra.equals(palabraBuscar)) {
                                sinonimos.add(palabra);
                            }
                        }
                    }

                    if (encontrado && !sinonimos.isEmpty()) {
                        System.out.printf("Sinónimos de %s: ", palabraBuscar);
                        for (int i = 0; i < sinonimos.size(); i++) {
                            if (i == sinonimos.size() - 1) {
                                System.out.print(sinonimos.get(i));
                            } else {
                                System.out.print(sinonimos.get(i) + ", ");
                            }
                        }
                        System.out.println();
                    } else if (encontrado) {
                        String respuesta = System.console()
                                .readLine("No conozco sinónimos de esa palabra ¿quiere añadir alguno? (s/n): ");
                        if (respuesta.equals("s")) {
                            String sinonimoAnadir = System.console().readLine("Introduzca un sinónimo de %s: ",
                                    palabraBuscar);
                            diccionario.put(sinonimoAnadir, diccionario.get(palabraBuscar));
                            System.out.println("Gracias por enseñarme nuevos sinónimos");
                        }
                    }
                }

            }
        }
    }
}
