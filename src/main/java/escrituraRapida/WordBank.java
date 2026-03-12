package escrituraRapida;

import java.util.Random;

/**
 * WordBank class to manage game vocabulary based on difficulty.
 * @author TuNombre
 */
public class WordBank {

    // Palabras cortas y sin tildes para empezar
    private static final String[] EASY = {
            "GUITARRA"
    };

    // Palabras más largas y con combinaciones de letras
    private static final String[] MEDIUM = {
            "GUITARRA"

    };

    // Palabras complejas, largas o con tildes (si decides incluirlas)
    private static final String[] HARD = {
            "GUITARRA"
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
