import java.awt.*;
import java.util.*;
import java.util.List;
import java.util.concurrent.*;

public class MemoriaDominioDeDoctrina {
    private List<Versiculo> versiculos;
    private int nivel;
    private int puntos;
    private Random random;
    private Scanner scanner;
    private int vidas;
    private int racha;
    private int mejorRacha;

    public MemoriaDominioDeDoctrina() {
        versiculos = new ArrayList<>();
        nivel = 1;
        puntos = 0;
        vidas = 3;
        racha = 0;
        mejorRacha = 0;
        random = new Random();
        scanner = new Scanner(System.in);
        inicializarVersiculos();
    }

    private void inicializarVersiculos() {
        // Versículos del Antiguo Testamento
        versiculos.add(new Versiculo("… esta es mi obra y mi gloria: Llevar a cabo la inmortalidad y la vida eterna del hombre", "Moisés 1:39", "Antiguo Testamento"));
        versiculos.add(new Versiculo("Y el Señor llamó Sion a su pueblo, porque eran uno en corazón y voluntad", "Moisés 7:18", "Antiguo Testamento"));
        versiculos.add(new Versiculo("El Señor prometió a Abraham que su descendencia llevaría 'este ministerio y sacerdocio a todas las naciones'", "Abraham 2:9–11", "Antiguo Testamento"));
        versiculos.add(new Versiculo("Como espíritus, fuimos 'organizad[o]s antes que existiera el mundo'", "Abraham 3:22–23", "Antiguo Testamento"));
        versiculos.add(new Versiculo("… creó Dios al hombre a su imagen", "Génesis 1:26–27", "Antiguo Testamento"));
        versiculos.add(new Versiculo("… el hombre […] se allegará a su mujer, y serán una sola carne", "Génesis 2:24", "Antiguo Testamento"));
        versiculos.add(new Versiculo("… ¿cómo, pues, haría yo este gran mal y pecaría contra Dios?", "Génesis 39:9", "Antiguo Testamento"));
        versiculos.add(new Versiculo("Los Diez Mandamientos", "Éxodo 20:3–17", "Antiguo Testamento"));
        versiculos.add(new Versiculo("… escogeos hoy a quién sirváis", "Josué 24:15", "Antiguo Testamento"));
        versiculos.add(new Versiculo("¿Y quién estará en su lugar santo? El limpio de manos y puro de corazón", "Salmos 24:3–4", "Antiguo Testamento"));
        versiculos.add(new Versiculo("Confía en Jehová con todo tu corazón […] y él enderezará tus veredas", "Proverbios 3:5–6", "Antiguo Testamento"));
        versiculos.add(new Versiculo("… aunque vuestros pecados sean como la grana, como la nieve serán emblanquecidos", "Isaías 1:18", "Antiguo Testamento"));
        versiculos.add(new Versiculo("Ay de los que a lo malo llaman bueno, y a lo bueno, malo", "Isaías 5:20", "Antiguo Testamento"));
        versiculos.add(new Versiculo("La restauración del Evangelio es 'una obra maravillosa y un prodigio'", "Isaías 29:13–14", "Antiguo Testamento"));
        versiculos.add(new Versiculo("Ciertamente llevó [Jesucristo] nuestras enfermedades y sufrió nuestros dolores", "Isaías 53:3–5", "Antiguo Testamento"));
        versiculos.add(new Versiculo("Las bendiciones del ayuno apropiado", "Isaías 58:6–7", "Antiguo Testamento"));
        versiculos.add(new Versiculo("[Retráete] […] de hacer tu voluntad en mi día santo, y [llámalo] delicia", "Isaías 58:13–14", "Antiguo Testamento"));
        versiculos.add(new Versiculo("Antes que te formase en el vientre […] te di por profeta a las naciones", "Jeremías 1:4–5", "Antiguo Testamento"));
        versiculos.add(new Versiculo("El profeta es 'atalaya a la casa de Israel'", "Ezequiel 3:16–17", "Antiguo Testamento"));
        versiculos.add(new Versiculo("La Biblia y el Libro de Mormón 'serán uno solo en tu mano'", "Ezequiel 37:15–17", "Antiguo Testamento"));
        versiculos.add(new Versiculo("Dios 'levantará un reino que no será jamás destruido'", "Daniel 2:44–45", "Antiguo Testamento"));
        versiculos.add(new Versiculo("… Jehová el Señor […] revel[a] su secreto a sus siervos los profetas", "Amós 3:7", "Antiguo Testamento"));
        versiculos.add(new Versiculo("Las bendiciones de pagar el diezmo", "Malaquías 3:8–10", "Antiguo Testamento"));
        versiculos.add(new Versiculo("Elías 'hará volver […] el corazón de los hijos hacia los padres'", "Malaquías 4:5–6", "Antiguo Testamento"));

// Versículos del Nuevo Testamento
        versiculos.add(new Versiculo("Así alumbre vuestra luz delante de los hombres", "Mateo 5:14–16", "Nuevo Testamento"));
        versiculos.add(new Versiculo("Venid a mí todos los que estáis trabajados y cargados, y yo os haré descansar", "Mateo 11:28–30", "Nuevo Testamento"));
        versiculos.add(new Versiculo("Jesús dijo: '… a ti te daré las llaves del reino de los cielos'", "Mateo 16:15–19", "Nuevo Testamento"));
        versiculos.add(new Versiculo("Amarás al Señor tu Dios […]. Amarás a tu prójimo", "Mateo 22:36–39", "Nuevo Testamento"));
        versiculos.add(new Versiculo("[Q]ue os ha nacido hoy, en la ciudad de David, un Salvador, que es CRISTO el Señor", "Lucas 2:10–12", "Nuevo Testamento"));
        versiculos.add(new Versiculo("Jesucristo mandó que participáramos de la Santa Cena 'en memoria de [Él]'", "Lucas 22:19–20", "Nuevo Testamento"));
        versiculos.add(new Versiculo("… porque un espíritu no tiene carne ni huesos como veis que yo tengo", "Lucas 24:36–39", "Nuevo Testamento"));
        versiculos.add(new Versiculo("… el que no naciere de agua y del Espíritu no puede entrar en el reino de Dios", "Juan 3:5", "Nuevo Testamento"));
        versiculos.add(new Versiculo("Porque de tal manera amó Dios al mundo que ha dado a su Hijo Unigénito", "Juan 3:16", "Nuevo Testamento"));
        versiculos.add(new Versiculo("El que quiera hacer la voluntad de él conocerá si la doctrina es de Dios", "Juan 7:17", "Nuevo Testamento"));
        versiculos.add(new Versiculo("Y esta es la vida eterna: que te conozcan a ti, el único Dios verdadero, y a Jesucristo", "Juan 17:3", "Nuevo Testamento"));
        versiculos.add(new Versiculo("… vuestro cuerpo es templo del Espíritu Santo", "1 Corintios 6:19–20", "Nuevo Testamento"));
        versiculos.add(new Versiculo("Pero en el Señor, ni el varón es sin la mujer, ni la mujer sin el varón", "1 Corintios 11:11", "Nuevo Testamento"));
        versiculos.add(new Versiculo("… así como en Adán todos mueren, así también en Cristo todos serán vivificados", "1 Corintios 15:20–22", "Nuevo Testamento"));
        versiculos.add(new Versiculo("En la resurrección hay tres grados de gloria", "1 Corintios 15:40–42", "Nuevo Testamento"));
        versiculos.add(new Versiculo("Dios reunirá 'todas las cosas en Cristo, en la dispensación del cumplimiento de los tiempos'", "Efesios 1:10", "Nuevo Testamento"));
        versiculos.add(new Versiculo("La Iglesia está edificada 'sobre el fundamento de los apóstoles y profetas, siendo la principal piedra del ángulo Jesucristo mismo'", "Efesios 2:19–20", "Nuevo Testamento"));
        versiculos.add(new Versiculo("… el día del Señor […] no vendrá sin que antes venga la apostasía", "2 Tesalonicenses 2:1–3", "Nuevo Testamento"));
        versiculos.add(new Versiculo("… las Sagradas Escrituras […] te pueden hacer sabio para la salvación", "2 Timoteo 3:15–17", "Nuevo Testamento"));
        versiculos.add(new Versiculo("El Padre Celestial es el 'Padre de los espíritus'", "Hebreos 12:9", "Nuevo Testamento"));
        versiculos.add(new Versiculo("Y si alguno de vosotros tiene falta de sabiduría, pídala a Dios", "Santiago 1:5–6", "Nuevo Testamento"));
        versiculos.add(new Versiculo("… la fe, si no tiene obras, es muerta", "Santiago 2:17–18", "Nuevo Testamento"));
        versiculos.add(new Versiculo("… también ha sido predicado el evangelio a los muertos", "1 Pedro 4:6", "Nuevo Testamento"));
        versiculos.add(new Versiculo("… Y fueron juzgados los muertos […] según sus obras", "Apocalipsis 20:12", "Nuevo Testamento"));

// Versículos del Libro de Mormón
        versiculos.add(new Versiculo("Iré y haré lo que el Señor ha mandado", "1 Nefi 3:7", "Libro de Mormón"));
        versiculos.add(new Versiculo("Adán cayó para que los hombres existiesen; y existen los hombres para que tengan gozo", "2 Nefi 2:25", "Libro de Mormón"));
        versiculos.add(new Versiculo("son libres para escoger la libertad y la vida eterna, o la cautividad y la muerte", "2 Nefi 2:27", "Libro de Mormón"));
        versiculos.add(new Versiculo("todos son iguales ante Dios", "2 Nefi 26:33", "Libro de Mormón"));
        versiculos.add(new Versiculo("Dios dará a los hijos de los hombres línea por línea, precepto por precepto", "2 Nefi 28:30", "Libro de Mormón"));
        versiculos.add(new Versiculo("Deleitaos en las palabras de Cristo; porque he aquí, las palabras de Cristo os dirán todas las cosas que debéis hacer", "2 Nefi 32:3", "Libro de Mormón"));
        versiculos.add(new Versiculo("debéis orar siempre", "2 Nefi 32:8–9", "Libro de Mormón"));
        versiculos.add(new Versiculo("cuando os halláis al servicio de vuestros semejantes, solo estáis al servicio de vuestro Dios", "Mosíah 2:17", "Libro de Mormón"));
        versiculos.add(new Versiculo("aquellos que guardan los mandamientos de Dios son bendecidos en todas las cosas", "Mosíah 2:41", "Libro de Mormón"));
        versiculos.add(new Versiculo("despoj[aos] del hombre natural, y [haceos] santo[s] por la expiación de Cristo el Señor", "Mosíah 3:19", "Libro de Mormón"));
        versiculos.add(new Versiculo("Creed en Dios; creed que él tiene toda sabiduría", "Mosíah 4:9", "Libro de Mormón"));
        versiculos.add(new Versiculo("bautiza[os] en el nombre del Señor, como testimonio de que habéis concertado un convenio con él", "Mosíah 18:8–10", "Libro de Mormón"));
        versiculos.add(new Versiculo("Y él saldrá, sufriendo dolores, aflicciones y tentaciones de todas clases", "Alma 7:11–13", "Libro de Mormón"));
        versiculos.add(new Versiculo("es necesario que se realice una expiación, un sacrificio infinito y eterno", "Alma 34:9–10", "Libro de Mormón"));
        versiculos.add(new Versiculo("no te dej[es] llevar más por las concupiscencias de tus ojos", "Alma 39:9", "Libro de Mormón"));
        versiculos.add(new Versiculo("la maldad nunca fue felicidad", "Alma 41:10", "Libro de Mormón"));
        versiculos.add(new Versiculo("es sobre la roca de nuestro Redentor donde debéis establecer vuestro fundamento", "Helamán 5:12", "Libro de Mormón"));
        versiculos.add(new Versiculo("me he sometido a la voluntad del Padre en todas las cosas desde el principio", "3 Nefi 11:10–11", "Libro de Mormón"));
        versiculos.add(new Versiculo("[sed] perfectos así como yo, o como vuestro Padre que está en los cielos es perfecto", "3 Nefi 12:48", "Libro de Mormón"));
        versiculos.add(new Versiculo("venid a mí y sed bautizados, para que seáis santificados por la recepción del Espíritu Santo", "3 Nefi 27:20", "Libro de Mormón"));
        versiculos.add(new Versiculo("no recibís ningún testimonio sino hasta después de la prueba de vuestra fe", "Éter 12:6", "Libro de Mormón"));
        versiculos.add(new Versiculo("si los hombres vienen a mí, entonces haré que las cosas débiles sean fuertes para ellos", "Éter 12:27", "Libro de Mormón"));
        versiculos.add(new Versiculo("la caridad es el amor puro de Cristo", "Moroni 7:45–48", "Libro de Mormón"));
        versiculos.add(new Versiculo("[pedid] con un corazón sincero, con verdadera intención, teniendo fe en Cristo; y por el poder del Espíritu Santo podréis conocer la verdad de todas las cosas", "Moroni 10:4–5", "Libro de Mormón"));

// Versículos de Doctrina y Convenios
        versiculos.add(new Versiculo("José Smith vio a dos Personajes, cuyo fulgor y gloria no admiten descripción", "José Smith—Historia 1:15–20", "Doctrina y Convenios e Historia de la Iglesia"));
        versiculos.add(new Versiculo("la única iglesia verdadera y viviente", "Doctrina y Convenios 1:30", "Doctrina y Convenios e Historia de la Iglesia"));
        versiculos.add(new Versiculo("sea por mi propia voz o por la voz de mis siervos, es lo mismo", "Doctrina y Convenios 1:37–38", "Doctrina y Convenios e Historia de la Iglesia"));
        versiculos.add(new Versiculo("Mirad hacia mí en todo pensamiento; no dudéis; no temáis", "Doctrina y Convenios 6:36", "Doctrina y Convenios e Historia de la Iglesia"));
        versiculos.add(new Versiculo("hablaré a tu mente y a tu corazón por medio del Espíritu Santo", "Doctrina y Convenios 8:2–3", "Doctrina y Convenios e Historia de la Iglesia"));
        versiculos.add(new Versiculo("El Sacerdocio Aarónico tiene las llaves del ministerio de ángeles, y del evangelio de arrepentimiento, y del bautismo", "Doctrina y Convenios 13:1", "Doctrina y Convenios e Historia de la Iglesia"));
        versiculos.add(new Versiculo("el valor de las almas es grande a la vista de Dios", "Doctrina y Convenios 18:10–11", "Doctrina y Convenios e Historia de la Iglesia"));
        versiculos.add(new Versiculo("¡cuán grande no será vuestro gozo si me trajereis muchas almas!", "Doctrina y Convenios 18:15–16", "Doctrina y Convenios e Historia de la Iglesia"));
        versiculos.add(new Versiculo("yo, Jesucristo, he padecido estas cosas por todos", "Doctrina y Convenios 19:16–19", "Doctrina y Convenios e Historia de la Iglesia"));
        versiculos.add(new Versiculo("recibiréis la palabra del profeta como si viniera de mi propia boca", "Doctrina y Convenios 21:4–6", "Doctrina y Convenios e Historia de la Iglesia"));
        versiculos.add(new Versiculo("con poder y gran gloria me revelaré desde los cielos y moraré en rectitud con los hombres sobre la tierra mil años", "Doctrina y Convenios 29:10–11", "Doctrina y Convenios e Historia de la Iglesia"));
        versiculos.add(new Versiculo("el matrimonio lo decretó Dios", "Doctrina y Convenios 49:15–17", "Doctrina y Convenios e Historia de la Iglesia"));
        versiculos.add(new Versiculo("quien se ha arrepentido de sus pecados es perdonado", "Doctrina y Convenios 58:42–43", "Doctrina y Convenios e Historia de la Iglesia"));
        versiculos.add(new Versiculo("a vosotros os es requerido perdonar a todos los hombres", "Doctrina y Convenios 64:9–11", "Doctrina y Convenios e Historia de la Iglesia"));
        versiculos.add(new Versiculo("por Jesucristo los mundos son y fueron creados", "Doctrina y Convenios 76:22–24", "Doctrina y Convenios e Historia de la Iglesia"));
        versiculos.add(new Versiculo("Yo, el Señor, estoy obligado cuando hacéis lo que os digo", "Doctrina y Convenios 82:10", "Doctrina y Convenios e Historia de la Iglesia"));
        versiculos.add(new Versiculo("en sus ordenanzas se manifiesta el poder de la divinidad", "Doctrina y Convenios 84:20–22", "Doctrina y Convenios e Historia de la Iglesia"));
        versiculos.add(new Versiculo("buscad conocimiento, tanto por el estudio como por la fe", "Doctrina y Convenios 88:118", "Doctrina y Convenios e Historia de la Iglesia"));
        versiculos.add(new Versiculo("Las bendiciones de vivir la Palabra de Sabiduría", "Doctrina y Convenios 89:18–21", "Doctrina y Convenios e Historia de la Iglesia"));
        versiculos.add(new Versiculo("El Sacerdocio de Melquisedec tiene poder y autoridad para administrar en las cosas espirituales", "Doctrina y Convenios 107:8", "Doctrina y Convenios e Historia de la Iglesia"));
        versiculos.add(new Versiculo("los derechos del sacerdocio no pueden ser gobernados ni manejados sino conforme a los principios de la rectitud", "Doctrina y Convenios 121:36, 41–42", "Doctrina y Convenios e Historia de la Iglesia"));
        versiculos.add(new Versiculo("Dios ha revelado su poder, su gloria y su amor en todas las cosas", "Doctrina y Convenios 130:18–19", "Doctrina y Convenios e Historia de la Iglesia"));
        versiculos.add(new Versiculo("si somos fieles, seremos exaltados", "Doctrina y Convenios 132:19", "Doctrina y Convenios e Historia de la Iglesia"));
    }

    public void jugar() {
        System.out.println("\n¡Bienvenido al Desafío de Dominio de Doctrina: Memorizar!");
        System.out.println("Pon a prueba tu conocimiento de las escrituras y alcanza la mejor puntuación.");

        while (true) {
            mostrarMenuPrincipal();
            int eleccion = obtenerEleccionUsuario(1, 6);

            if (eleccion == 6) {
                System.out.println("\n¡Gracias por jugar! Tu puntuación final es: " + puntos);
                break;
            }

            List<Versiculo> versiculosSeleccionados = seleccionarVersiculos(eleccion);
            String libroSeleccionado = obtenerNombreLibro(eleccion);

            System.out.println("\nPreparando el desafío con los Dominios de Doctrina de: \"" + libroSeleccionado + "\"");

            if (versiculosSeleccionados.isEmpty()) {
                System.out.println("Error: No hay versículos disponibles para el libro seleccionado.");
                continue;
            }

            jugarRonda(versiculosSeleccionados);

            if (vidas == 0) {
                mostrarGameOver();
                break;
            }

            System.out.print("\n¿Quieres continuar con otro libro? (s/n): ");
            if (!scanner.nextLine().equalsIgnoreCase("s")) {
                break;
            }
        }

        scanner.close();
    }

    private void mostrarMenuPrincipal() {
        System.out.println("\n--- Menú Principal ---");
        System.out.println("1. Antiguo Testamento");
        System.out.println("2. Nuevo Testamento");
        System.out.println("3. Libro de Mormón");
        System.out.println("4. Doctrina y Convenios e Historia de la Iglesia");
        System.out.println("5. Todos los libros");
        System.out.println("6. Salir del juego");
        System.out.print("Ingresa el número de tu elección (1-6): ");
    }

    private int obtenerEleccionUsuario(int min, int max) {
        while (true) {
            try {
                int eleccion = Integer.parseInt(scanner.nextLine());
                if (eleccion >= min && eleccion <= max) {
                    return eleccion;
                } else {
                    System.out.print("Opción no válida. Intenta de nuevo: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Por favor, ingresa un número válido: ");
            }
        }
    }

    private List<Versiculo> seleccionarVersiculos(int eleccion) {
        List<Versiculo> versiculosSeleccionados = new ArrayList<>();
        String libroSeleccionado = obtenerNombreLibro(eleccion);

        for (Versiculo v : versiculos) {
            if (libroSeleccionado.equals("Todos los libros") || v.getLibro().equals(libroSeleccionado)) {
                versiculosSeleccionados.add(v);
            }
        }

        return versiculosSeleccionados.isEmpty() ? new ArrayList<>(versiculos) : versiculosSeleccionados;
    }

    private String obtenerNombreLibro(int eleccion) {
        switch (eleccion) {
            case 1: return "Antiguo Testamento";
            case 2: return "Nuevo Testamento";
            case 3: return "Libro de Mormón";
            case 4: return "Doctrina y Convenios e Historia de la Iglesia";
            default: return "Todos los libros";
        }
    }

    private void jugarRonda(List<Versiculo> versiculosSeleccionados) {
        if (versiculosSeleccionados.isEmpty()) {
            System.out.println("Error: No hay versículos disponibles para jugar.");
            return;
        }

        while (vidas > 0) {
            Versiculo versiculoActual = versiculosSeleccionados.get(random.nextInt(versiculosSeleccionados.size()));
            int modoJuego = random.nextInt(3);

            List<String> opciones = generarOpciones(versiculosSeleccionados, versiculoActual, modoJuego);
            if (opciones.isEmpty()) {
                System.out.println("Error: No se pudieron generar opciones para este versículo. Saltando a la siguiente ronda.");
                continue;
            }

            mostrarPregunta(versiculoActual, modoJuego, opciones);
            int respuesta = obtenerEleccionUsuario(1, opciones.size());

            verificarRespuesta(opciones, respuesta, versiculoActual, modoJuego);

            if (vidas == 0) break;

            System.out.print("\n¿Quieres continuar jugando? (s/n): ");
            if (!scanner.nextLine().equalsIgnoreCase("s")) {
                break;
            }
        }
    }

    private List<String> generarOpciones(List<Versiculo> versiculos, Versiculo correcto, int modoJuego) {
        List<String> opciones = new ArrayList<>();
        opciones.add(correcto.getReferencia());
        Set<Integer> indicesUsados = new HashSet<>();
        indicesUsados.add(versiculos.indexOf(correcto));

        while (opciones.size() < 4) {
            int indiceAleatorio = random.nextInt(versiculos.size());
            if (!indicesUsados.contains(indiceAleatorio)) {
                Versiculo v = versiculos.get(indiceAleatorio);
                opciones.add(v.getReferencia());
                indicesUsados.add(indiceAleatorio);
            }
        }

        Collections.shuffle(opciones);
        return opciones;
    }

    private void mostrarPregunta(Versiculo versiculoActual, int modoJuego, List<String> opciones) {
        System.out.println("\n=== Nivel " + nivel + " | Puntos: " + puntos + " | Vidas: " + vidas + " | Racha: " + racha + " | Mejor Racha: " + mejorRacha + " ===");
        System.out.println("--------------------------------------------------------------------");
        switch (modoJuego) {
            case 0:
                System.out.println("Frase clave: \"" + versiculoActual.getTexto() + "\"");
                System.out.println("--------------------------------------------------------------------");
                System.out.println("Selecciona la Referencia de la frase clave:");
                break;
            case 1:
                System.out.println("Referencia de la Frase Clave: \"" + versiculoActual.getReferencia() + "\"");
                System.out.println("--------------------------------------------------------------------");
                System.out.println("Selecciona la Frase clave del pasaje:");
                break;
            case 2:
                System.out.println("Completa la siguiente frase:");
                System.out.println(opciones.get(0)); // Frase incompleta
                System.out.println("--------------------------------------------------------------------");
                System.out.println("Selecciona las palabras que completan correctamente la frase:");
                opciones.remove(0); // Remover la frase incompleta de las opciones
                break;
        }
        System.out.println("--------------------------------------------------------------------");
        for (int i = 0; i < opciones.size(); i++) {
            System.out.println((i + 1) + ". " + opciones.get(i));
        }
        System.out.println("--------------------------------------------------------------------");
        System.out.print("Tu respuesta (1-4): ");
    }

    private void verificarRespuesta(List<String> opciones, int respuesta, Versiculo correcto, int modoJuego) {
        if (opciones.get(respuesta - 1).equals(correcto.getReferencia())) {
            System.out.println("\n¡Correcto! Ganaste 10 puntos.");
            puntos += 10;
            racha++;
            mejorRacha = Math.max(racha, mejorRacha);
        } else {
            System.out.println("\nIncorrecto. La respuesta correcta era: " + correcto.getReferencia());
            vidas--;
            racha = 0;
            if (vidas > 0) {
                System.out.println("Te quedan " + vidas + " vidas.");
            }
        }
    }

    private void mostrarGameOver() {
        System.out.println("\n========================================");
        System.out.println("             GAME OVER");
        System.out.println("========================================");
        System.out.println("Puntuación final: " + puntos);
        System.out.println("Nivel alcanzado: " + nivel);
        System.out.println("Mejor racha: " + mejorRacha);
        System.out.println("========================================");
        System.out.println("¡Gracias por jugar! Sigue estudiando las escrituras.");
    }

    private List<String> obtenerOpcionesAleatoriasPalabras(List<Versiculo> versiculos, String palabrasCorrectas) {
        List<String> opciones = new ArrayList<>();
        while (opciones.size() < 3) {
            Versiculo randomVersiculo = versiculos.get(random.nextInt(versiculos.size()));
            String[] palabras = randomVersiculo.getTexto().split("\\s+");
            if (palabras.length >= 3) {
                int inicio = random.nextInt(palabras.length - 2);
                String opcion = String.join(" ", Arrays.copyOfRange(palabras, inicio, inicio + 3));
                if (!opcion.equals(palabrasCorrectas) && !opciones.contains(opcion)) {
                    opciones.add(opcion);
                }
            }
        }
        return opciones;
    }

    private List<String> obtenerOpcionesAleatorias(List<Versiculo> versiculos, Versiculo actual, boolean esReferencia) {
        List<String> opciones = new ArrayList<>();
        while (opciones.size() < 3) {
            Versiculo randomVersiculo = versiculos.get(random.nextInt(versiculos.size()));
            String opcion = esReferencia ? randomVersiculo.getReferencia() : randomVersiculo.getTexto();
            if (!opcion.equals(esReferencia ? actual.getReferencia() : actual.getTexto()) && !opciones.contains(opcion)) {
                opciones.add(opcion);
            }
        }
        return opciones;
    }

    public static void main(String[] args) {
        MemoriaDominioDeDoctrina juego = new MemoriaDominioDeDoctrina();
        juego.jugar();
    }
}

/*class Versiculo {
    private String texto;
    private String referencia;
    private String libro;

    public Versiculo(String texto, String referencia, String libro) {
        this.texto = texto;
        this.referencia = referencia;
        this.libro = libro;
    }

    public String getTexto() {
        return texto;
    }

    public String getReferencia() {
        return referencia;
    }

    public String getLibro() {
        return libro;
    }
}*/

