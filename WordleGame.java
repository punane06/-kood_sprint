package sprint;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

public class WordleGame {

    // ANSI värvikoodid
    private final String GREEN = "\u001B[32m";
    private final String YELLOW = "\u001B[33m";
    private final String RESET = "\u001B[0m";

    public static void main(String[] args) {
        // Kuna static on keelatud, loome objekti ja käivitame mängu sealt
        WordleGame game = new WordleGame();
        game.start(args);
    }

    public void start(String[] args) {
        // 1. Kontrolli käsurea argumenti (indeksit)
        if (args.length == 0) {
            return; // Või kuva veateade ja lõpeta viisakalt
        }

        // 2. Loe sõna failist wordle-words.txt
        String secretWord = loadSecretWord(args[0]);
        if (secretWord == null) {
            return; // Fail puudu või indeks vale
        }

        // 3. Loo üks Scanner kogu programmi elueaks
        Scanner scanner = new Scanner(System.in);

        // 4. Käivita mängu loogika
        play(scanner, secretWord);
    }

    private String loadSecretWord(String indexArg) {
        try {
            List<String> words = Files.readAllLines(Paths.get("wordle-words.txt"));
            int index = Integer.parseInt(indexArg);
            if (index >= 0 && index < words.size()) {
                return words.get(index).toUpperCase();
            }
        } catch (IOException | NumberFormatException e) {
            // Käitu viisakalt: faili puudumine või vale indeks ei tohi programmi krahhida
        }
        return null;
    }

    private void play(Scanner scanner, String secretWord) {
        int attempts = 0;
        final int MAX_ATTEMPTS = 6;
        boolean won = false;

        // Küsi kasutajanime statistika jaoks
        System.out.println("Enter username:");
        String username = scanner.hasNextLine() ? scanner.nextLine() : "Unknown";

        while (attempts < MAX_ATTEMPTS && !won) {
            System.out.println("Attempts remaining: " + (MAX_ATTEMPTS - attempts));
            System.out.println("Enter your guess:");

            if (!scanner.hasNextLine()) break;
            String guess = scanner.nextLine().toUpperCase();

            if (guess.length() != 5) {
                System.out.println("Please enter a 5-letter word.");
                continue;
            }

            attempts++;
            String feedback = getFeedback(guess, secretWord);
            System.out.println(feedback);

            if (guess.equals(secretWord)) {
                won = true;
                System.out.println("Correct!");
            }
        }

        if (!won) {
            System.out.println("Game over! The word was: " + secretWord);
        }

        // Salvesta statistika
        saveStats(username, secretWord, attempts, won ? "win" : "loss");
        
        // Paku statistika vaatamise võimalust
        System.out.println("View stats? (yes/no)");
        if (scanner.hasNextLine() && scanner.nextLine().equalsIgnoreCase("yes")) {
            showStats();
        }
    }

    private String getFeedback(String guess, String secret) {
        // See on koht, kus toimub värvimise loogika
        // Roheline: guess[i] == secret[i]
        // Kollane: secret sisaldab guess[i], aga vales kohas
        // Valge: puudub üldse
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            char c = guess.charAt(i);
            if (c == secret.charAt(i)) {
                sb.append(GREEN).append(c).append(RESET);
            } else if (secret.contains(String.valueOf(c))) {
                sb.append(YELLOW).append(c).append(RESET);
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    private void saveStats(String user, String word, int att, String res) {
        try (FileWriter fw = new FileWriter("stats.csv", true)) {
            fw.write(user + "," + word + "," + att + "," + res + "\n");
        } catch (IOException e) {
            // Handle gracefully
        }
    }

    private void showStats() {
        try {
            List<String> lines = Files.readAllLines(Paths.get("stats.csv"));
            for (String line : lines) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("No stats available yet.");
        }
    }
}