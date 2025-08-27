import java.util.*;

class Question {
    String question, option1, option2, option3, option4, correctAnswer;

    Question(String q, String o1, String o2, String o3, String o4, String ans) {
        question = q;
        option1 = o1;
        option2 = o2;
        option3 = o3;
        option4 = o4;
        correctAnswer = ans;
    }
}

class OnlineExam {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("===== Welcome to Online Examination System =====");
        if (!login()) {
            System.out.println("Invalid login. Exiting...");
            return;
        }

        List<Question> questions = loadQuestions();
        int score = conductExam(questions);

        System.out.println("\n===== Exam Finished =====");
        System.out.println("Your Score: " + score + " / " + questions.size());
    }

    
    private static boolean login() {
        System.out.print("Enter username: ");
        String user = sc.nextLine();
        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        
        return user.equals("student") && pass.equals("oasis");
    }

    // Load questions
    private static List<Question> loadQuestions() {
        List<Question> list = new ArrayList<>();
        list.add(new Question("Which keyword is used to inherit a class in Java?",
                "implement", "extends", "inherits", "super", "B"));
        list.add(new Question("Which of these is not a primitive data type?",
                "int", "float", "String", "char", "C"));
        list.add(new Question("Which OOP principle does Java support?",
                "Encapsulation", "Polymorphism", "Inheritance", "All of the above", "D"));
        return list;
    }

    
    private static int conductExam(List<Question> questions) {
        int score = 0;

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println("\nQ" + (i + 1) + ". " + q.question);
            System.out.println("A. " + q.option1);
            System.out.println("B. " + q.option2);
            System.out.println("C. " + q.option3);
            System.out.println("D. " + q.option4);
            System.out.print("Your answer (A/B/C/D): ");
            String ans = sc.nextLine().toUpperCase();

            if (ans.equals(q.correctAnswer)) {
                score++;
            }
        }
        return score;
    }
}
