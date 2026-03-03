import java.util.ArrayList;
import java.util.HashMap;

/**
 *
 * @author Oscar
 * 08/27/25
 * 0.1.0
 */
public class Markov {
    private static String BEGINS_SENTENCE = "__$";
    private String prevWord;
    private HashMap<String, ArrayList<String>> words;
    private static String PUNCTUATION_MARKS = ".!?$";

    public Markov() {
    this.words = new HashMap<String, ArrayList<String>>();
    this.prevWord = BEGINS_SENTENCE;
    }


    public String getSentence() {

        return BEGINS_SENTENCE;
    }

    public void addFromFile(String fileName) {

    }

    void addWord(String word) {

    }

    String randomWord(String randWord) {
        return null;
    }

    public String toString() {
        return null;
    }

    HashMap<String, ArrayList<String>> getWords() {
        return words;
    }

    void addLine(String line) {

    }

    public static boolean endsWithPunctuation() {
        return false;
    }



}
