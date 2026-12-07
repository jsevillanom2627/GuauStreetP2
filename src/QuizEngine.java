import java.util.ArrayList;
import java.util.Scanner;

public class QuizEngine {

    //VARIABLES

    private QuestionBank questionBank;
    private ArrayList<GameRecord> gameRecords;
    private int aciertosAcumulados;   //control para rachas
    private int fallosAcumulados;  // controla GO
    private int aciertos;     //total correctas
    private int fallos;       //total  incorrectas
    private Scanner scanner;

    public QuizEngine() {
        this.questionBank = new QuestionBank();
        this.gameRecords = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        this.resetearContadoresPartida();
    }

    // control de juego
    public void startQuiz(){
        boolean continuarJugando = true;

        while (continuarJugando){
            this.iniciarJuego();   //ronda completa

            //te atreves a intentarlo?
            String reintentar = "";

            do{
                System.out.print("\nTe atreves a intentarlo nuevamente? (Si/No): ");
                reintentar = this.scanner.nextLine().trim().toUpperCase();
                if(!reintentar.equals("S")&& !reintentar.equals("N")&&
                !reintentar.equals("SI")&&!reintentar.equals("NO")){
                    System.out.println("Opcion no valida. Por favor, introduce 'S' o 'N'.");
                }
            }while(!reintentar.equals("S")&& !reintentar.equals("N")&&
            !reintentar.equals("SI")&&!reintentar.equals("NO"));

            if(reintentar.equals("S")|| reintentar.equals("SI")){
                this.questionBank.reiniciarUsadas();
                this.resetearContadoresPartida();
            }else{
                continuarJugando = false;
                this.mostrarHistorialPartidas();
            }
        }
    }

// partida individual

    private void iniciarJuego() {
        System.out.println("==================================================");
        System.out.println("     CUESTIONARIO DE TENENCIA RESPONSABLE  ");
        System.out.println("==================================================");

        String username = "";
        do {
            System.out.print("Introduce tu nombre de usuario: ");
            username = this.scanner.nextLine().trim();
            if (username.isEmpty()) {
                System.out.println(" El nombre de usuario no puede estar vacío.");
            }

        } while (username.isEmpty());

        //validacion categoria
        String categoria = "";
        do {
            System.out.println("\nSelecciona una categoría:");
            System.out.println(" 1. Cuidado y Alimentación");
            System.out.println(" 2. Tenencia Responsable");
            System.out.println(" 3. Cuestionario General (Todas)");
            System.out.print("Opción (1-3): ");
            categoria = this.scanner.nextLine().trim();
            if (!categoria.equals("1") && !categoria.equals("2") && !categoria.equals("3")) {
                System.out.println("Categoría inválida. Elige 1, 2 o 3.");
            }

        } while (!categoria.equals("1") && !categoria.equals("2") && !categoria.equals("3"));

        //Lectura y validacion de preguntas

        int totalPreguntas = 0;

        do {
            System.out.println("\n¿Cuantas preguntas te atreves a responder?(5 a 10): ");
            try {
                totalPreguntas = Integer.parseInt(this.scanner.nextLine().trim());
                if (totalPreguntas < 5 || totalPreguntas > 10) {
                    System.out.println("El numero de preguntas debe estar entre 5 e 10.");
                }
            }catch(NumberFormatException e){
                System.out.println("Entrada inválida. Por favor, introduce un número entero.");
            }
        }while (totalPreguntas<5||totalPreguntas>10);

        //bucle de preguntas en ronda
        int preguntasRespondidas = 0;
        boolean gameOver = false;

        while (preguntasRespondidas < totalPreguntas && !gameOver) {
            Question q = this.questionBank.obtenerPreguntaAleatoria(categoria);
            System.out.println("\n--------------------------------------------------");
            System.out.println("Pregunta " + (preguntasRespondidas + 1) + " de " + totalPreguntas + ":");
            System.out.println(q.getTexto());

            Answer[] opciones = q.getAnswers();
            char[] letras = {'A', 'B', 'C'};
            for (int i = 0; i < opciones.length; i++) {
                System.out.println(" " + letras[i] + ") " + opciones[i].getTexto());
            }

            // Lectura y validación de la opción elegida (A, B, C)
            String respStr = "";
            int indiceRespuesta = -1;
            do {
                System.out.print("Tu respuesta (A, B, C): ");
                respStr = this.scanner.nextLine().trim().toUpperCase();
                if (respStr.equals("A")) indiceRespuesta = 0;
                else if (respStr.equals("B")) indiceRespuesta = 1;
                else if (respStr.equals("C")) indiceRespuesta = 2;
                else System.out.println(" Respuesta inválida. Debes seleccionar A, B o C.");
            } while (indiceRespuesta == -1);

            // Evaluación de aciertos, rachas y fallos
            if (opciones[indiceRespuesta].isCorrecto()) {
                System.out.println(" ¡Correcto!");
                this.aciertos++;
                this.aciertosAcumulados++;
                this.fallosAcumulados = 0; // Se resetea el contador de fallos seguidos

                // Regla R3: Bonus por 3 aciertos seguidos
                if (this.aciertosAcumulados == 3) {
                    System.out.println(" ¡BONUS POR RACHA! Has acertado 3 preguntas seguidas. ");
                    this.aciertosAcumulados = 0;
                }
            } else {
                System.out.println(" Respuesta incorrecta.");
                this.fallos++;
                this.fallosAcumulados++;
                this.aciertosAcumulados = 0; // Se rompe la racha de aciertos

                // Regla R6: Game Over por 3 fallos seguidos
                if (this.fallosAcumulados == 3) {
                    System.out.println("\n ¡GAME OVER! Has cometido 3 fallos consecutivos.");
                    gameOver = true;
                }
            }

            preguntasRespondidas++;
        }

// 5. Fin de la ronda: cálculo de % y nota final (MR1 a MR4)
        double porcentaje = (this.aciertos * 100.0) / preguntasRespondidas;
        String nota = this.evaluarMensajeRendimiento(porcentaje);

        System.out.println("\n==================================================");
        System.out.println("              RESUMEN DE LA PARTIDA ");
        System.out.println("==================================================");
        System.out.println("Jugador: " + username);
        System.out.println("Aciertos: " + this.aciertos + " de " + preguntasRespondidas);
        System.out.println("Rendimiento: " + String.format("%.2f", porcentaje) + "%");
        System.out.println("Nota Final: " + nota);

// Crear objeto GameRecord y añadirlo al ArrayList del historial
        GameRecord record = new GameRecord(username, this.aciertos, preguntasRespondidas, porcentaje, nota);
        this.gameRecords.add(record);
    }

    // Evalúa la nota final según las fronteras de porcentaje (MR1 a MR4)
    public String evaluarMensajeRendimiento(double porcentaje) {
        long pct = Math.round(porcentaje);
        if (pct <= 33) {
            return "MR1: Yo me revisaría un poco más los cuidados básicos...";
        } else if (pct <= 66) {
            return "MR2: ¡Vas bien! Nociones claras, pero podría estar mejor.";
        } else if (pct < 100) {
            return "MR3: ¡Casi perfecto! Demuestras una gran responsabilidad.";
        } else {
            return "MR4: ¡Excelente trabajo! Serás un tutor ejemplar.";
        }
    }

    // Muestra el historial acumulado al finalizar la sesión (TD-R9)
    public void mostrarHistorialPartidas() {
        System.out.println("\n==================================================");
        System.out.println(" HISTORIAL ACUMULADO DE PARTIDAS ");
        System.out.println("==================================================");
        if (this.gameRecords.isEmpty()) {
            System.out.println("No hay partidas registradas.");
        } else {
            for (int i = 0; i < this.gameRecords.size(); i++) {
                System.out.println("Partida #" + (i + 1) + " -> " + this.gameRecords.get(i).toString());
            }
        }
        System.out.println("==================================================");
        System.out.println(" ¡Gracias por jugar! Hasta pronto. ");
    }

    // Restablece contadores internos para una nueva ronda
    public void resetearContadoresPartida() {
        this.aciertos = 0;
        this.fallos = 0;
        this.aciertosAcumulados = 0;
        this.fallosAcumulados = 0;
    }
}












