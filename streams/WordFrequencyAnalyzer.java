import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*
 * Scenario: Word Frequency Analyzer
 *
 * A company wants to analyse customer feedback
 * and identify frequently occurring words.
 *
 * Requirements:
 * 1. Store customer feedback in a List.
 * 2. Convert sentences into lowercase.
 * 3. Split sentences into individual words.
 * 4. Use flatMap() to combine all words into one stream.
 * 5. Use groupingBy() to group identical words.
 * 6. Use counting() to calculate word frequencies.
 * 7. Display each word and its frequency.
 */

public class WordFrequencyAnalyzer {

    public static void main(String[] args) {

        List<String> feedback = Arrays.asList(
                "Java is easy",
                "Java is powerful",
                "Streams make Java easy"
        );

        // Calculate frequency of every word.
        Map<String, Long> wordFrequency = feedback.stream()

                // Convert sentences into lowercase.
                .map(String::toLowerCase)

                // Split each sentence into individual words.
                .flatMap(sentence ->
                        Arrays.stream(sentence.split("\\s+")))

                // Group identical words and count occurrences.
                .collect(Collectors.groupingBy(
                        word -> word,
                        Collectors.counting()
                ));

        System.out.println("Word Frequency:");

        wordFrequency.forEach((word, count) ->
                System.out.println(word + " : " + count));
    }
}