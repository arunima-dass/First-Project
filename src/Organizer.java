
/**
 * Notes Organizer: sorts messy notes from inbox.txt into topics (defined in topics.txt) by keyword, and writes the result to organized.txt.
 * @author Arunima Dass
 * @version 1.1
 */

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class Organizer {
    public static void main(String[] args) throws IOException {
        List<String> notes = readNotes("inbox.txt");
        Map<String, List<String>> topics = loadTopics("topics.txt");
        Map<String, List<String>> sorted = sortNotes(notes, topics);

        writeOutput(sorted, "organized.txt");
        System.out.println("Organized " + notes.size() + " notes into organized.txt");
    }

    static List<String> readNotes(String fileName) throws IOException {
        checkFileExists(fileName);
        List<String> notes = new ArrayList<>();
        for (String line : Files.readAllLines(Paths.get(fileName))) {
            if (!line.isBlank()) {
                notes.add(line.trim());
            }
        }
        return notes;
    }

    static Map<String, List<String>> loadTopics(String fileName) throws IOException {
        checkFileExists(fileName);
        // Use LinkedHashMap to preserve the order of topics as they appear in the file.
        // The order of topics is important for the output, as we want to maintain the
        // same order in organized.txt.
        Map<String, List<String>> topics = new LinkedHashMap<>();
        for (String line : Files.readAllLines(Paths.get(fileName))) {
            if (line.isBlank())
                continue;
            // Limit the split to 2 parts to avoid splitting keywords that may contain
            // colons.
            String[] parts = line.split(":", 2);
            if (parts.length < 2)
                continue;
            String topic = parts[0].trim();
            List<String> keywords = new ArrayList<>();
            for (String word : parts[1].split(",")) {
                // skip blank keywords and trim whitespace, also convert to lowercase for
                // case-insensitive matching
                if (!word.isBlank()) {
                    keywords.add(word.trim().toLowerCase());
                }
            }
            topics.put(topic, keywords);
        }
        return topics;
    }

    // Returns the first topic that matches a keyword in the note, or
    // "Uncategorized" if no match is found.
    // The search is case-insensitive, as both the note and keywords are converted
    // to lowercase.
    // Keep in mind that the order of topics matters, as the first matching topic
    // will be returned.
    // A #tag at the start of a note takes priority over keywords.
    static String findTopic(String note, Map<String, List<String>> topics) {
        String taggedTopic = findTagTopic(note, topics);
        if (taggedTopic != null) {
            return taggedTopic;
        }
        String lower = note.toLowerCase();
        for (String topic : topics.keySet()) {
            for (String keyword : topics.get(topic)) {
                if (lower.contains(keyword)) {
                    return topic;
                }
            }
        }
        return "Uncategorized";
    }

    // A note starting with a tag like "#music" goes straight to that topic, so the
    // user can override keyword matching when it guesses wrong.
    static String findTagTopic(String note, Map<String, List<String>> topics) {
        if (!note.startsWith("#"))
            return null;
        String tag = note.split(" ")[0].substring(1);
        if (tag.isEmpty())
            return null;
        for (String topic : topics.keySet()) {
            if (topic.equalsIgnoreCase(tag)) {
                return topic;
            }
        }
        return null;
    }

    // Sorts the notes into topics based on keywords, preserving the order of topics
    // as they appear in the topics map. Notes that do not match any topic are
    // placed in the "Uncategorized" topic.
    // Uncategorized are always placed at the end of the sorted map
    static Map<String, List<String>> sortNotes(List<String> notes, Map<String, List<String>> topics) {
        Map<String, List<String>> sorted = new LinkedHashMap<>();
        for (String topic : topics.keySet()) {
            sorted.put(topic, new ArrayList<>());
        }
        sorted.put("Uncategorized", new ArrayList<>());

        for (String note : notes) {
            String topic = findTopic(note, topics);
            sorted.get(topic).add(note);
        }
        return sorted;
    }

    static void writeOutput(Map<String, List<String>> sorted, String fileName) throws IOException {
        List<String> lines = new ArrayList<>();
        for (String topic : sorted.keySet()) {
            if (sorted.get(topic).isEmpty())
                continue;
            lines.add("## " + topic);
            for (String note : sorted.get(topic)) {
                lines.add("- " + note);
            }
            lines.add("");
        }
        Files.write(Paths.get(fileName), lines);
    }

    // Checks if the specified file exists, and exits the program with an error
    // message if it does not.
    static void checkFileExists(String fileName) {
        if (!Files.exists(Paths.get(fileName))) {
            System.out.println("Error: can't find " + fileName);
            System.exit(1);
        }
    }
}