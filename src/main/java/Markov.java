import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

import static javax.swing.UIManager.put;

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
    words.put(BEGINS_SENTENCE, new ArrayList<>());
    }


    public String getSentence() {

        String sentence = "";
        String currentWord = randomWord(BEGINS_SENTENCE);
        sentence = currentWord + " ";

        while(!endsWithPunctuation(currentWord)) {
            currentWord = randomWord(currentWord);
            sentence = sentence + currentWord + " ";
        }
        return sentence.trim();
    }

    public void addFromFile(String fileName) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;

            while((line = br.readLine()) != null){
                addLine(line);

            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error reading file " + fileName);
        }
    }

    void addWord(String word) {
        if(endsWithPunctuation(prevWord)) {
            if(!words.containsKey(BEGINS_SENTENCE)){
                ArrayList<String> addedWord = new ArrayList<>();
                words.put(BEGINS_SENTENCE, addedWord);
            }
            words.get(BEGINS_SENTENCE).add(word);

        } else {
            if(!words.containsKey(prevWord)) {
                ArrayList<String> addedWord = new ArrayList<>();
                words.put(prevWord, addedWord);
            }
            words.get(prevWord).add(word);
        }
        this.prevWord = word;
    }

    String randomWord(String randWord) {


        ArrayList<String> list = words.get(randWord);
        if(list == null) {
            return null;
        }
        Random rand = new Random();
        int randIndex = rand.nextInt(list.size());

        return list.get(randIndex);




    }

    public String toString() {
        return words.toString();
    }

    HashMap<String, ArrayList<String>> getWords() {
        return words;
    }

    void addLine(String line) {
        if(line.length() > 0) {
            String[] splitSentence = line.split("\\s+");

            for(String word : splitSentence){
                if(word.length() > 0) {
                    addWord(word);
                }
            }
        }



    }

    public static boolean endsWithPunctuation(String word) {

        int lastChar = word.charAt(word.length() - 1);
        if(PUNCTUATION_MARKS.indexOf(lastChar) != -1) {
            return true;
        }
        return false;
    }



}
