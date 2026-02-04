public class Question {
    String questionText;
    String[] options;
    int correctIndex;
    String difficulty; // Optional

    public Question(String questionText, String[] options, int correctIndex) {
        this.questionText = questionText;
        this.options = options;
        this.correctIndex = correctIndex;
    }

    public boolean askQuestion(Scanner sc) {
        // Display question and get answer
    }
}