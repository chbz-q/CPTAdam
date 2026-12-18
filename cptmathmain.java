import arc.*;

public class cptmathmain{
    
    //METHODS
    
    
    //____________________________________________________________
    // Load Quiz Names Method
    
    
    public static String[] loadQuizNames(){
            TextInputFile QuizNames = new TextInputFile("quizzes.txt");
            
            int intLines = 0;
            
            //Pass 1: Length of File
            while(QuizNames.eof() == false){
                intLines = intLines + 1;
                QuizNames.readLine();
            }
            QuizNames.close();
            
            
            
            String strQuizzes[];
            strQuizzes = new String[intLines];

            
            
            //Pass 2: Filling Array
            QuizNames = new TextInputFile("quizzes.txt");
            
            for(int intCount = 0; intCount<intLines; intCount++){
                strQuizzes[intCount] = QuizNames.readLine();
            }
            QuizNames.close();
            
            return strQuizzes;
            
        }
   
   
    //____________________________________________________________
    // Load Quizzes Method
    
        public static String[][] loadQuiz(String strFileName){
            TextInputFile Quiz = new TextInputFile(strFileName);
           
           int intLines = 0;
           
            //Pass 1: Length of File
            while(Quiz.eof() == false){
                intLines = intLines + 1;
                Quiz.readLine();
            }
            Quiz.close();
            
            String strQuestions[][];
            strQuestions = new String[intLines/4][5];
            
            
            //Pass 2: Filling Array
            Quiz = new TextInputFile(strFileName);
            int intRandom;
            
            for(int intCount = 0; intCount<intLines/4; intCount++){
                strQuestions[intCount][0] = Quiz.readLine();
                strQuestions[intCount][1] = Quiz.readLine();
                strQuestions[intCount][2] = Quiz.readLine();
                strQuestions[intCount][3] = Quiz.readLine();
                intRandom = (int)(Math.random()*100)+1;
                strQuestions[intCount][4] = String.valueOf(intRandom); //valueOf takes a value pf an int and converts to string

            }
            Quiz.close();
            
            return strQuestions;
            
        }
    
    
    //____________________________________________________________
    // Main
    
    public static void main(String[] args){
        Console con = new Console();
        
        
        // Catches Quiz Name Defining Method
        String[] strQuizzes = cptmathmain.loadQuizNames();
        
        // Catches Quiz Questions Method
        String strQuizSelection = con.readLine();
        String[][] strQuestions = cptmathmain.loadQuiz(strQuizSelection);
        
        con.println(strQuestions[0][0]);
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
}
