



package escrituraRapida;

import java.util.Random;

/**
 * WordBank class to manage game vocabulary based on difficulty.
 * @author TuNombre
 */
public class WordBank1 {

    // Palabras cortas y sin tildes para empezar
    private static final String[] EASY = {
            "CASA", "sol", "Luna", "PERRO", "gato", "Mesa", "LIBRO", "azul", "Mar", "FLOR",
            "pan", "AGUA", "Fuego", "tierra", "AIRE", "roca", "RIO", "nube", "Cielo", "ARBOL",
            "Hoja", "FRUTA", "verde", "ROJO", "negro", "Blanco", "DIA", "noche", "Amigo", "FAMILIA",
            "niño", "Niña", "HOMBRE", "mujer", "Puerta", "VENTANA", "camino", "MONTE", "playa", "Isla",
            "BARCO", "tren", "Carro", "AVION", "calle", "Plaza", "PARQUE", "silla", "CAMA", "vaso",
            "LaMpArA", "pErRo", "GaTo", "mEsA", "LiBrO", "aZuL", "MaR", "fLoR", "CaSa", "SoL"
    };

    // Palabras más largas y con combinaciones de letras
    private static final String[] MEDIUM = {
            "GUITARRA", "estrella", "Ventana", "TECLADO", "cuaderno", "MONTAÑA", "trabajo", "ESCRITO",

            "Computadora", "pantalla", "RATON", "programa", "Codigo", "ALGORITMO", "sistema", "Memoria",
            "TeCnOlOgIa", "inFoRmAcIoN", "internet", "REDES", "Servidor", "cliente", "PaQuEtE", "DATOS",

            "hola!", "¿listo?", "rapido!", "vamos.", "sigue,", "bien.", "perfecto!", "continua...",
            "Atencion:", "error!", "correcto.", "mal?", "escribe!", "termina.", "empieza!", "listo.",

            "Programar!", "Java.", "codigo,", "Clase:", "Metodo;", "Variable.", "objeto?", "Paquete!",
            "FuNcIoN", "cOnStAnTe", "ArReGlO", "BuClE", "condicion?", "resultado.", "mensaje!", "dato.",

            "computadora", "Pantalla", "RATON", "programador", "Codigo.", "variable,", "Clase:", "Metodo;",
            "estructura", "DATOS", "compilador", "InTeRfAz", "proceso", "Sistema!", "mensaje?",
            "servidor", "Cliente", "Paquete.", "memoria;", "archivo", "Entrada:", "salida!",

            "internet", "ReDeS", "conexion.", "usuario?", "contraseña!", "seguridad", "acceso.",
            "respuesta,", "consulta:", "resultado!",

            "ventilador", "electricidad", "energia.", "bateria!", "circuito?", "tecnologia",
            "dispositivo", "configuracion.", "actualizar!", "instalar?",

            "proyecto", "equipo.", "trabajar!", "organizar", "planificar:", "resolver?"
    };

    // Palabras complejas, largas o con tildes (si decides incluirlas)
    private static final String[] HARD = {
            "ESTERNOCLEIDOMASTOIDEO", "desarrollador", "Constitucion", "PARALELEPIPEDO", "abstraccion",

            "electroencefalograma", "MICROSCOPICO", "Otorrinolaringologo", "interdisciplinario", "CrOnOmEtRaJe",
            "hiperconectividad", "SUBDESARROLLADO", "anticonstitucional", "ReVoLuCiOnArIo", "metamorfosis",

            "¡Increible!", "¿Programacion?", "extraordinario.", "incomprensible!", "complicadisimo...",
            "Desarrollo;", "Arquitectura:", "Sincronizacion!", "paradigma?", "computacional.",

            "Responsabilidad", "InTeRnAcIoNaLiZaCiOn", "hipopotomonstrosesquipedaliofobia",
            "DesCoMpOsIcIoN", "reconfiguracion", "optimización", "implementacion", "CONCEPTUALIZACION",
            "hiperparametrizacion", "Desmaterializacion",

            "electromagnetismo", "DESOXIRRIBONUCLEICO", "OtOrRiNoLaRiNgOlOgIa", "hipercomplejidad",
            "interoperabilidad", "microprocesador", "configuracionAvanzada", "revolucionario",
            "descentralizacion", "superestructura",

            "¡Extraordinario!", "¿Implementacion?", "desproporcionadamente.", "incomprensiblemente!",
            "complicadisimo...", "sincronizacionTotal;", "arquitecturaModular:", "hiperparametro?",
            "computacionalmente.", "reconfiguracion!",

            "Transubstanciacion", "DesCoMpLeJiDaD", "institucionalizacion", "hiperconectividadGlobal",
            "desmaterializacionDigital", "conceptualizacionAvanzada", "desproporcionado",
            "metodologicamente", "inconstitucionalidad", "responsabilizacion",

            "anticonstitucionalmente", "electrocardiograma", "magnetohidrodinamica",
            "hipopotomonstrosesquipedaliofobia", "desoxirribonucleotido", "bioingenieriaAvanzada",
            "superconductividad", "interdisciplinariedad", "hiperparametrizacionTotal",
            "recontextualizacion", "desestabilizacion!", "¿Internacionalizacion?"
    };

    private static final Random random = new Random();

    /**
     * Returns a random word based on the level.
     * @param level The current game level.
     * @return A word from the corresponding difficulty list.
     */
    public static String getWordForLevel(int level) {
        if (level <= 10) {
            return EASY[random.nextInt(EASY.length)];
        } else if (level <= 25) {
            return MEDIUM[random.nextInt(MEDIUM.length)];
        } else {
            return HARD[random.nextInt(HARD.length)];
        }
    }
}