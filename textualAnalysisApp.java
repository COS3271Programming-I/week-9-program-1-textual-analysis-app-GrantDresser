import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class textualAnalysisApp {

    public static void main(String[] args) throws FileNotFoundException {
        Scanner console = new Scanner(System.in);

        System.out.print("enter input file name: ");
        String fileName = console.nextLine();

        Scanner input = new Scanner(new File(fileName));

        int letters = 0;
        int words = 0;
        int sentences = 0;

        while (input.hasNextLine()) {
            String line = input.nextLine();

            for (int i = 0; i < line.length(); i++) {
                char ch = line.charAt(i);

                // count letters
                if (Character.isLetter(ch)) {
                    letters++;
                }

                // count words (spaces)
                if (ch == ' ') {
                    words++;
                }

                // count sentences
                if (ch == '.' || ch == '!' || ch == '?') {
                    sentences++;
                }
            }
        }

        input.close();

        // adjust word count (+1 if file not empty)
        if (letters > 0) {
            words++;
        }

        double avgLettersPerWord = (double) letters / words;
        double avgWordsPerSentence = (double) words / sentences;

        // round to nearest 0.1
        avgLettersPerWord = Math.round(avgLettersPerWord * 10) / 10.0;
        avgWordsPerSentence = Math.round(avgWordsPerSentence * 10) / 10.0;

        System.out.println("\nResults:");
        System.out.println("Letters: " + letters);
        System.out.println("Words: " + words);
        System.out.println("Sentences: " + sentences);
        System.out.println("Avg letters per word: " + avgLettersPerWord);
        System.out.println("Avg words per sentence: " + avgWordsPerSentence);

        console.close();
    }
}