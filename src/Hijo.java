import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;


public class Hijo {

    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Please provide the input file name.");
            return;
        }

        String archivo = args[0];


        try (BufferedReader br = new BufferedReader(new FileReader(archivo));
             FileWriter fwLowercase = new FileWriter("lowercase_" + new File(archivo).getName() + ".res");
             FileWriter fwVowelCount = new FileWriter("vowel_count_" + new File(archivo).getName() + ".res")) {

            String linea;
            int totalVowels = 0;
            int wordCount = 0;

            while ((linea = br.readLine()) != null) {
                String[] words = linea.split("\\s+");
                for (String word : words) {
                    String lowerCaseWord = word.toLowerCase();
                    fwLowercase.write(lowerCaseWord + System.lineSeparator());
                    totalVowels += countVowels(lowerCaseWord);
                    wordCount++;
                }
            }

            fwVowelCount.write("Total Vowels: " + totalVowels + System.lineSeparator());
            fwVowelCount.write("Total Words: " + wordCount + System.lineSeparator());
            if (wordCount > 0) {
                fwVowelCount.write("Average Vowels per Word: " + (double) totalVowels / wordCount + System.lineSeparator());
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static int countVowels(String word) {
        int count = 0;
        for (char c : word.toCharArray()) {
            if ("aeiouáéíóú".indexOf(c) != -1) {
                count++;
            }
        }
        return count;
    }
}