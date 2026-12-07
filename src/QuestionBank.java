import java.util.Random;

public class QuestionBank {


    //  atributos
    private Question[] questions;
    private boolean[] usadas; // para no repetir preguntas
    private Random random;

    //CONTRUCTORes
    public QuestionBank() {
        this.questions = new Question[40];
        this.usadas = new boolean[40];
        this.random = new Random();
        this.cargarPreguntas();
    }

    private void cargarPreguntas() {

        // =========================================================================
        // CATEGORÍA 1: CUIDADO Y ALIMENTACIÓN (Preguntas 0 a 19)
        // =========================================================================
        this.questions[0] = new Question(
                "¿Qué alimento es altamente tóxico para perros y gatos?",
                "1",
                new Answer[]{
                        new Answer("Chocolate y cacao", true),
                        new Answer("Pollo cocido sin sal", false),
                        new Answer("Manzana sin semillas", false)
                }
        );

        this.questions[1] = new Question(
                "¿Con qué frecuencia se debe cambiar el agua del bebedero de una mascota?",
                "1",
                new Answer[]{
                        new Answer("Una vez a la semana", false),
                        new Answer("Diariamente con agua fresca y limpia", true),
                        new Answer("Cada 3 o 4 días", false)
                }
        );

        this.questions[2] = new Question(
                "¿Cuál es el tipo de champú adecuado para bañar a un perro?",
                "1",
                new Answer[]{
                        new Answer("Champú de uso humano con aroma fuerte", false),
                        new Answer("Champú específico para perros adaptado a su pH", true),
                        new Answer("Detergente lavavajillas", false)
                }
        );

        this.questions[3] = new Question(
                "¿Por qué no es recomendable dar huesos cocidos a los perros?",
                "1",
                new Answer[]{
                        new Answer("Porque engordan demasiado", false),
                        new Answer("Pueden astillarse y causar perforaciones estomacales", true),
                        new Answer("Porque pierden el apetito por el pienso", false)
                }
        );

        this.questions[4] = new Question(
                "¿Qué síntoma indica que una mascota puede estar sufriendo deshidratación?",
                "1",
                new Answer[]{
                        new Answer("Encías secas y pérdida de elasticidad en la piel", true),
                        new Answer("Trufa (nariz) húmeda y limpia", false),
                        new Answer("Pelaje excesivamente brillante", false)
                }
        );

        this.questions[5] = new Question(
                "¿Qué aminoácido esencial debe estar imprescindiblemente en la dieta de un gato?",
                "1",
                new Answer[]{
                        new Answer("Taurina", true),
                        new Answer("Glucosa de caña", false),
                        new Answer("Sodio puro", false)
                }
        );

        this.questions[6] = new Question(
                "¿Cuál es la forma correcta de almacenar el pienso seco de tu mascota?",
                "1",
                new Answer[]{
                        new Answer("Al aire libre expuesto al sol", false),
                        new Answer("En un recipiente hermético en un lugar fresco y seco", true),
                        new Answer("En el congelador a bajo cero", false)
                }
        );

        this.questions[7] = new Question(
                "¿A qué edad se inicia habitualmente el destete en cachorros y gatitos?",
                "1",
                new Answer[]{
                        new Answer("A las 2 semanas de vida", false),
                        new Answer("Entre las 4 y 8 semanas de vida", true),
                        new Answer("A los 6 meses de edad", false)
                }
        );

        this.questions[8] = new Question(
                "¿Por qué no se debe dar leche de vaca a gatos adultos?",
                "1",
                new Answer[]{
                        new Answer("No digieren bien la lactosa y les causa trastornos digestivos", true),
                        new Answer("Porque les altera el comportamiento", false),
                        new Answer("Porque les destruye el esmalte dental", false)
                }
        );

        this.questions[9] = new Question(
                "¿Qué fruta es segura para ofrecer como premio a un perro (sin pepitas)?",
                "1",
                new Answer[]{
                        new Answer("Uvas y pasas", false),
                        new Answer("Manzana", true),
                        new Answer("Aguacate", false)
                }
        );

        this.questions[10] = new Question(
                "¿Cada cuánto tiempo se recomienda cepillar el pelo a un perro de pelaje largo?",
                "1",
                new Answer[]{
                        new Answer("Una vez al mes", false),
                        new Answer("Diariamente o varias veces por semana", true),
                        new Answer("Solo cuando se le bañe", false)
                }
        );

        this.questions[11] = new Question(
                "¿Qué riesgo principal conlleva la obesidad en perros y gatos?",
                "1",
                new Answer[]{
                        new Answer("Ninguno, solo están más corpulentos", false),
                        new Answer("Aumenta el riesgo de diabetes, problemas articulares y cardiacos", true),
                        new Answer("Mejora su resistencia al frío", false)
                }
        );

        this.questions[12] = new Question(
                "¿Qué comederos son más higiénicos para prevenir la acumulación de bacterias?",
                "1",
                new Answer[]{
                        new Answer("Plástico poroso", false),
                        new Answer("Acero inoxidable o cerámica", true),
                        new Answer("Madera sin tratar", false)
                }
        );

        this.questions[13] = new Question(
                "¿A qué temperatura se debe ofrecer la comida a un perro o gato?",
                "1",
                new Answer[]{
                        new Answer("Hirviendo para esterilizarla", false),
                        new Answer("A temperatura ambiente o ligeramente templada", true),
                        new Answer("Directamente congelada", false)
                }
        );

        this.questions[14] = new Question(
                "¿Qué fruta es muy peligrosa para los perros por producir fallo renal?",
                "1",
                new Answer[]{
                        new Answer("Uvas y pasas", true),
                        new Answer("Plátano", false),
                        new Answer("Sandía sin semillas", false)
                }
        );

        this.questions[15] = new Question(
                "¿Qué función cumplen los premios o snacks dentales en perros?",
                "1",
                new Answer[]{
                        new Answer("Sustituir las vacunas anuales", false),
                        new Answer("Ayudar a reducir el sarro y la placa bacteriana", true),
                        new Answer("Cambiar el color de los dientes", false)
                }
        );

        this.questions[16] = new Question(
                "¿Por qué es fundamental cepillar regularmente a los gatos?",
                "1",
                new Answer[]{
                        new Answer("Para evitar la formación de bolas de pelo en su estómago", true),
                        new Answer("Para evitar que maúllen por la noche", false),
                        new Answer("No es necesario porque se lavan solos", false)
                }
        );

        this.questions[17] = new Question(
                "¿Qué se debe hacer si se sospecha que una mascota ha ingerido un tóxico?",
                "1",
                new Answer[]{
                        new Answer("Esperar 24 horas a ver si mejora", false),
                        new Answer("Acudir urgentemente al veterinario con el producto ingerido", true),
                        new Answer("Darle aceite de oliva o sal de mesa", false)
                }
        );

        this.questions[18] = new Question(
                "¿Cuál de los siguientes productos del hogar es extremadamente peligroso para mascotas?",
                "1",
                new Answer[]{
                        new Answer("Raticidas y venenos para plagas", true),
                        new Answer("Juguetes de caucho natural", false),
                        new Answer("Camas de algodón", false)
                }
        );

        this.questions[19] = new Question(
                "¿Cómo debe realizarse el cambio de marca de pienso en una mascota?",
                "1",
                new Answer[]{
                        new Answer("Cambiándolo de golpe de un día para otro", false),
                        new Answer("De forma progresiva mezclando ambos piensos durante 7-10 días", true),
                        new Answer("Dejando a la mascota en ayuno durante 2 días", false)
                }
        );

        // =========================================================================
        // CATEGORÍA 2: TENENCIA RESPONSABLE (Preguntas 20 a 39)
        // =========================================================================
        this.questions[20] = new Question(
                "¿Qué elemento de identificación es obligatorio para censar e identificar a tu mascota?",
                "2", // Nota: categorizado en "2"
                new Answer[]{
                        new Answer("Una chapa de tela casera", false),
                        new Answer("Microchip homologado e inscrito en el registro oficial", true),
                        new Answer("Un tatuaje visible en la oreja", false)
                }
        );


        this.questions[21] = new Question(
                "¿Qué beneficio sanitario y ético aporta la esterilización o castración responsable?",
                "2",
                new Answer[]{
                        new Answer("Previene camadas no deseadas y reduce el riesgo de tumores", true),
                        new Answer("Garantiza que el perro no vuelva a ladrar", false),
                        new Answer("Es una medida meramente estética", false)
                }
        );

        this.questions[22] = new Question(
                "¿Qué debes llevar siempre contigo durante el paseo urbano con tu perro?",
                "2",
                new Answer[]{
                        new Answer("Juguetes de peluche grandes", false),
                        new Answer("Bolsas para heces y botella de agua para limpiar micciones", true),
                        new Answer("Comida empaquetada", false)
                }
        );

        this.questions[23] = new Question(
                "¿A qué edad aproximada se inicia la pauta de vacunación en cachorros?",
                "2",
                new Answer[]{
                        new Answer("A las 6-8 semanas de vida", true),
                        new Answer("Al cumplir el primer año de edad", false),
                        new Answer("A los 3 días de nacer", false)
                }
        );

        this.questions[24] = new Question(
                "¿Por qué es vital la desparasitación interna periódica de perros y gatos?",
                "2",
                new Answer[]{
                        new Answer("Para evitar parásitos intestinales y prevenir zoonosis (contagio a humanos)", true),
                        new Answer("Para que el pelaje huela mejor", false),
                        new Answer("Para que la mascota duerma más horas", false)
                }
        );

        this.questions[25] = new Question(
                "¿Qué significa fomentar la adopción frente a la compra de animales?",
                "2",
                new Answer[]{
                        new Answer("Dar un hogar a animales abandonados procedentes de refugios", true),
                        new Answer("Comprar animales de raza por internet", false),
                        new Answer("Capturar animales silvestres del bosque", false)
                }
        );

        this.questions[26] = new Question(
                "¿Qué consideración legal tiene el abandono de un animal de compañía?",
                "2",
                new Answer[]{
                        new Answer("Es una infracción grave o delito sancionado por la ley", true),
                        new Answer("Es una decisión personal sin repercusión legal", false),
                        new Answer("Solo conlleva una llamada de atención verbal", false)
                }
        );

        this.questions[27] = new Question(
                "¿Cómo se debe actuar ante problemas de conducta o miedos en un perro adoptado?",
                "2",
                new Answer[]{
                        new Answer("Utilizar castigos físicos para corregirlo", false),
                        new Answer("Tener paciencia, usar educación en positivo y consultar con un etólogo", true),
                        new Answer("Dejarlo aislado en la terraza", false)
                }
        );

        this.questions[28] = new Question(
                "¿Por qué no se debe dejar a un perro dentro de un coche cerrado al sol en verano?",
                "2",
                new Answer[]{
                        new Answer("Porque puede sufrir un golpe de calor mortal en pocos minutos", true),
                        new Answer("Porque se ensucian las tapicerías", false),
                        new Answer("Porque consume la batería del vehículo", false)
                }
        );

        this.questions[29] = new Question(
                "¿Qué norma básica de convivencia aplica al pasear perros en zonas urbanas?",
                "2",
                new Answer[]{
                        new Answer("Llevar al perro controlado con correa y recoger sus deyecciones", true),
                        new Answer("Dejarlo suelto en parques infantiles", false),
                        new Answer("Permitir que entre en recintos privados ajenos", false)
                }
        );

        this.questions[30] = new Question(
                "¿En qué consiste el método de adiestramiento basado en 'refuerzo positivo'?",
                "2",
                new Answer[]{
                        new Answer("Premiar y motivar las buenas conductas con premios o caricias", true),
                        new Answer("Sancionar al perro cada vez que comete un fallo", false),
                        new Answer("Usar collares de restricción de ahogo", false)
                }
        );

        this.questions[31] = new Question(
                "¿Qué documento sanitario oficial registra la historia clínica y vacunas de la mascota?",
                "2",
                new Answer[]{
                        new Answer("La cartilla sanitaria veterinaria o pasaporte oficial", true),
                        new Answer("El ticket del supermercado donde se compra el pienso", false),
                        new Answer("El contrato de alquiler de la vivienda", false)
                }
        );

        this.questions[32] = new Question(
                "¿Qué evaluación previa debe hacer una familia antes de incorporar una mascota?",
                "2",
                new Answer[]{
                        new Answer("Asegurar que dispone de tiempo, espacio y presupuesto para toda su vida", true),
                        new Answer("Comprarla por impulso durante una festividad", false),
                        new Answer("Comprobar si el color del pelo combina con la casa", false)
                }
        );

        this.questions[33] = new Question(
                "¿Con qué frecuencia se debe proteger a la mascota contra parásitos externos (pulgas/garrapatas)?",
                "2",
                new Answer[]{
                        new Answer("De forma continuada mediante pipetas, collares o comprimidos", true),
                        new Answer("Una vez cada 5 años", false),
                        new Answer("Solo si se observan garrapatas de gran tamaño", false)
                }
        );

        this.questions[34] = new Question(
                "¿Cuáles son las condiciones de habitabilidad mínimas para mantener una mascota?",
                "2",
                new Answer[]{
                        new Answer("Espacio limpio, seguro, protegido de inclemencias térmicas y con cobijo", true),
                        new Answer("Estar atado permanentemente con una cadena corta", false),
                        new Answer("Permanecer en un garaje a oscuras sin ventilación", false)
                }
        );

        this.questions[35] = new Question(
                "¿Por qué es obligatorio el uso de correa en la vía pública para los perros?",
                "2",
                new Answer[]{
                        new Answer("Para evitar atropellos, extravíos o conflictos con otros animales o personas", true),
                        new Answer("Porque a los perros no les gusta andar libremente", false),
                        new Answer("Es una recomendación opcional que no se aplica en ciudades", false)
                }
        );

        this.questions[36] = new Question(
                "¿A qué profesional o entidad acudir si encuentras un animal extraviado o herido?",
                "2",
                new Answer[]{
                        new Answer("A un centro veterinario, policía local o centro de recogida oficial", true),
                        new Answer("A un establecimiento comercial de ropa", false),
                        new Answer("Dejarlo sin prestar auxilio", false)
                }
        );

        this.questions[37] = new Question(
                "¿Qué implica el concepto de 'tutor responsable' de un animal de compañía?",
                "2",
                new Answer[]{
                        new Answer("Atender sus necesidades veterinarias, físicas, emocionales y de bienestar de por vida", true),
                        new Answer("Considerarlo un objeto de entretenimiento temporal", false),
                        new Answer("Atenderlo únicamente cuando se disponga de tiempo libre", false)
                }
        );

        this.questions[38] = new Question(
                "¿Qué vacuna es obligatoria por ley en la mayoría de normativas para perros y gatos?",
                "2",
                new Answer[]{
                        new Answer("La vacuna contra la Rabia", true),
                        new Answer("La vacuna contra el resfriado humano", false),
                        new Answer("La vacuna del moquillo aviar", false)
                }
        );

        this.questions[39] = new Question(
                "¿Qué actitud debe tomarse ante un cambio drástico e inesperado en la conducta de tu mascota?",
                "2",
                new Answer[]{
                        new Answer("Acudir al veterinario para descartar dolor, lesión o enfermedad subyacente", true),
                        new Answer("Ignorarlo esperando que se le pase solo", false),
                        new Answer("Regañarle sin averiguar la causa", false)
                }
        );
    }

        //aleatorias no repettidas segun categoria
        public Question obtenerPreguntaAleatoria(String categoriaElegida){

            int minIndex = 0;
            int maxIndex = 39;

            if (categoriaElegida.equals("1")) {
                minIndex = 0;
                maxIndex = 19;
            } else if (categoriaElegida.equals("2")) {
                minIndex = 20;
                maxIndex = 39;
            }// si es 3 el rango abara de 0 a 39

            int indiceGenerado;
            int intentos = 0;

            // indice dentro de rango:

            do {
                indiceGenerado = minIndex + this.random.nextInt(maxIndex - minIndex + 1);
                intentos++;
            } while (this.usadas[indiceGenerado] && intentos < 100);

            this.usadas[indiceGenerado] = true;
            return this.questions[indiceGenerado];
        }

        //reset preguntas usadas
    public void reiniciarUsadas() {
        for (int i = 0; i < this.usadas.length; i++) {
            this.usadas[i] = false;
        }
    }

    public Question[] getQuestions() {
        return this.questions;
    }

    public void setQuestions(Question[] questions) {
        this.questions = questions;
    }
}



