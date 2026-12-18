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
    // Bubble Sorting Method
    
    public static void sorting(String strQuestions[][], int intLength){
        
        int intRow;
        int intRow2;
        int intTop;
        int intBottom;
        
        String strQuestionSwap;
        String strAnswer1Swap;
        String strAnswer2Swap;
        String strAnswer3Swap;
        String strRandomizerSwap;
        
        for(intRow2 = 0; intRow2<intLength-1; intRow2++){
            
            for(intRow = 0; intRow<intLength-1; intRow++){
                intTop = Integer.parseInt(strQuestions[intRow][4]);
                intBottom = Integer.parseInt(strQuestions[intRow+1][4]);
                
                if(intTop > intBottom){
                    strQuestionSwap = strQuestions[intRow][0];
                    strQuestions[intRow][0] = strQuestions[intRow+1][0];
                    strQuestions[intRow+1][0] = strQuestionSwap;
                    
                    strAnswer1Swap = strQuestions[intRow][1];
                    strQuestions[intRow][1] = strQuestions[intRow+1][1];
                    strQuestions[intRow+1][1] = strAnswer1Swap;
                    
                    strAnswer2Swap = strQuestions[intRow][2];
                    strQuestions[intRow][2] = strQuestions[intRow+1][2];
                    strQuestions[intRow+1][2] = strAnswer2Swap;
                    
                    strAnswer3Swap = strQuestions[intRow][3];
                    strQuestions[intRow][3] = strQuestions[intRow+1][3];
                    strQuestions[intRow+1][3] = strAnswer3Swap;
                    
                    strRandomizerSwap = strQuestions[intRow][4];
                    strQuestions[intRow][4] = strQuestions[intRow+1][4];
                    strQuestions[intRow+1][4] = strRandomizerSwap;
                }
            }
            
        }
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
        
        // Catches Bubble Sorting Updates Questions List from Method
        cptmathmain.sorting(strQuestions, strQuestions.length);
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
}
