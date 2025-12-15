import java.util.Scanner;
public class QuestionService {

        Question[] questions = new Question[5];
        Scanner sc =new Scanner(System.in);
        String userAns[] = new String[5];

        public QuestionService() {
                questions[0] = new Question(1, "What is Java?", "Programming Language", "an island", "Coffee",
                                "none of the above", "A");
                questions[1] = new Question(2, "Which keyword is used to inherit a class in Java?", "implements",
                                "extends", "inherit", "super", "B");
                questions[2] = new Question(3, "Which method is the entry point of a Java program?", "start()", "run()",
                                "main()", "init()", "C");
                questions[3] = new Question(4, "Which of these is not a Java primitive data type?", "int", "float",
                                "String", "char", "C");
                questions[4] = new Question(5, "Which collection does not allow duplicate elements?", "List", "Set",
                                "Map", "ArrayList", "B");

        }

        public void displayQuestion() {
                for (Question que : questions) {
                        System.out.println(que.toString());
                }
        }
        public void playQuizz(){
                int i = 0;
                for (Question que :questions){
                        System.out.println("\nQue."+que.getId()+". "+que.getQuestion());
                        System.out.println("A) "+que.getOpt1());
                        System.out.println("B) "+que.getOpt2());
                        System.out.println("C) "+que.getOpt3());
                        System.out.println("D) "+que.getOpt4());
                        System.out.print("Enter Your Answer: ");
                        userAns[i] = sc.next();
                        i++;

                }
        }
        public void printScore(){
                int score = 0;
                for (int idx = 0; idx < userAns.length; idx++) {   
                        if(userAns[idx].equalsIgnoreCase(questions[idx].getAnswer())){
                                score++;
                        }
                }
                System.out.println("Your Score is: "+score);
        }

}
