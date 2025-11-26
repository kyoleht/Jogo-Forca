
import java.util.Random;
import java.util.Scanner;

public class JogoForca {
    public static void main(String[] args) {
        System.out.println("Welcome to Hangman!");
        
        String[] secretWords = {"programming", "soccer", "gym", "cafetery", "development"};

        Random random = new Random();

        // percorre o array e escolhe uma palavra aleatória
        int index = random.nextInt(secretWords.length);

        // palavra escolhida
        String secretWord = secretWords[index]; 

        // cria um array para substituir as letras por "_"
        char[] guessedLetters = new char [secretWord.length()];
        for (int i = 0; i < guessedLetters.length; i++) {
            guessedLetters[i] = '_';
        }

        int attemptsLeft = 5;

        
        while (attemptsLeft > 0 && String.valueOf(guessedLetters).contains("_")) {
            Scanner scanner = new java.util.Scanner(System.in);

            System.out.println("Guess a letter: ");
            
            // lê a letra digitada pelo usuário
            char letter = scanner.next().charAt(0);

            boolean letterFound = false;

            // verifica se a letra existe na palavra secreta
            for (int i = 0; i < secretWord.length(); i++) {
                if (secretWord.charAt(i) == letter) {
                    guessedLetters[i] = letter;
                    letterFound = true;
                } 

                if (!letterFound && secretWord.length() - 1 == i) {
                    attemptsLeft--;
                    System.out.println("Letter not found! Attempts left: " + attemptsLeft);
                }
            }

            // exibindo o progresso do jogador
            System.out.println("Current progress: " + String.valueOf(guessedLetters));

            if (String.valueOf(guessedLetters).equals(secretWord)) {
                System.out.println("Congratulations! You've guessed the word: " + secretWord);
            }

            if (attemptsLeft == 0) {
                System.out.println("Game over! The secret word was: " + secretWord);
            }
        }
    }
}