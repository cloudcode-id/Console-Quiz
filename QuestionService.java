import java.util.Scanner;

public class QuestionService {
    Question[] questions = new Question[5];
    String[] userSelection = new String[5];
    int score = 0;


    public QuestionService() {
        questions[0] = new Question(1, "size of int", "2", "6", "4", "8", "4");
        questions[1] = new Question(2, "size of double", "2", "6", "4", "8", "8");
        questions[2] = new Question(3, "size of char", "2", "6", "4", "8", "2");
        questions[3] = new Question(4, "size of long", "2", "6", "4", "8", "8");
        questions[4] = new Question(5, "size of boolean", "1", "2", "4", "8", "1");
    }



    public void displayQuestions() {
        Scanner sc = new Scanner(System.in);
        int i = 0;
        for(Question question : questions){
           System.out.println("Question no.: " + question.getId());
           System.out.println(question.getQuestion());

            System.out.println("Option 1: " + question.getOption1());
            System.out.println("Option 2: " + question.getOption2());
            System.out.println("Option 3: " + question.getOption3());
            System.out.println("Option 4: " + question.getOption4());

            
            userSelection[i] = sc.nextLine();
            i++;

            for(int j=0; j<userSelection.length; j++){
                if(userSelection[j].equals(question.getAnswer())){
                    score++;
                    break;
                }
            }

            System.out.println("Your score is: " + score);

            
        }

    }
}
