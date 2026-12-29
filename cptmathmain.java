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
    // Check if Quiz Name is Valid Method:
    public static boolean ValidQuiz(String strFileName){
        TextInputFile QuizNames = new TextInputFile("quizzes.txt");
        
        int intLines = 0;
        String strLineComp = "";
        boolean boolQuizName = false;
            
        //Pass 1: Length of File
        while(QuizNames.eof() == false){
            
            strLineComp = QuizNames.readLine();
            
            if(strLineComp.equalsIgnoreCase(strFileName)){
                boolQuizName = true;
            }
        }
        QuizNames.close();
        
        return boolQuizName;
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
    // Drawing the top bar Method:
    
    public static void drawTopBar(Console con, String strUsername, String strQuizSelection, int intScore, int intTotal){
        con.clear();
        
        int intBonus = 0;
        
        
        
        con.println("\t"+strUsername+"\t\t\t\t\t"+strQuizSelection+"\t\t\t\t\t"+intScore+"/"+intTotal);
        cptmathmain.linedraw(con);
        
    }
    
    //____________________________________________________________
    //Playing the quiz Method:
    
    public static int playQuiz(Console con, String strUsername, String strQuizSelection, String [][] strQuestions, boolean boolEgg){
        int intScore = 0;
        if(boolEgg == true){
            intScore = 1;
        }
        
        
        int intTotal = strQuestions.length;
        String strAnswer = "";
        
        for(int intCount = 1; intCount<=intTotal; intCount ++){
            cptmathmain.drawTopBar(con, strUsername, strQuizSelection, intScore, intTotal);
            cptmathmain.linedraw(con);
            con.println("Question # "+intCount);
            con.println(strQuestions[intCount-1][0]);
            strAnswer = con.readLine();
            if(strAnswer.equalsIgnoreCase(strQuestions[intCount-1][1]) || strAnswer.equalsIgnoreCase(strQuestions[intCount-1][2]) || strAnswer.equalsIgnoreCase(strQuestions[intCount-1][3])){
                con.println("");
                con.println("Correct!");
                con.sleep(1000);
                intScore = intScore + 1;
            }else{
                con.println("");
                con.println("Incorrect. The Correct answer would have been "+(strQuestions[intCount-1][1]));
                con.println("");
                con.println("");
                con.println("");
                con.println("");
                con.println("");
                con.println("");
                con.println("");
                con.println("");
                con.println("");
                con.println("");


                con.println("\t\t\t\t\t"+"Press enter to continue:");
                con.readLine();

            }
        }
        
        return intScore;
        
    }
    
    
    //____________________________________________________________
    //Writing the score to a the console method:
    
    public static void writeResults(Console con, String strUsername, String strQuizSelection, double dblPercent){
        con.clear();
        con.println("\t\t\t\t\t\t"+"Math Quiz Game");
        cptmathmain.linedraw(con);
        con.println("\t\t\t\t\t\t"+"Quiz Completed!");
        String strWord = "";
        
        if(dblPercent>=75){
            strWord = "Incredible job";
        }else if(dblPercent>=50){
            strWord = "Decent job";
        }else{
            strWord = "Better luck next time";
        }
        
        con.println("\t\t\t\t\t"+"    "+strWord+", "+strUsername+"!");
        cptmathmain.linedraw(con);
        con.println("Username: "+strUsername);
        con.println("Quiz Name: "+strQuizSelection);
        con.println("Percent Score: "+dblPercent+"%");
                
        con.println("Press enter to continue");
        con.readLine();
        

    }
    
    //____________________________________________________________
    //Writing the score to an external, new file method:
    
    public static void writeResultsFile(String strUsername, String strQuizSelection, double dblPercent){
        TextOutputFile Results = new TextOutputFile("results.txt", true);
        
        Results.println("Username: "+strUsername);
        Results.println("Quiz Name: "+strQuizSelection);
        Results.println("Percent Score: "+dblPercent+"%");
        Results.println("----------------------------------------------------------");
        Results.close();
        
    }
    
    //____________________________________________________________
    //Loading animation method:
    public static void loadinganimation(Console con){
        int intCount;
        int intBlank;
        
        con.clear();
        for(intCount = 1; intCount<2; intCount++){
            
            for(intBlank = 1; intBlank <=12; intBlank++){
                con.println("");
            }
            
            con.println("\t\t\t\t\t\t"+"Loading"+".");
            con.sleep(400);
            con.clear();
            
            
            for(intBlank = 1; intBlank <=12; intBlank++){
                con.println("");
            }
            con.println("\t\t\t\t\t\t"+"Loading"+"..");
            con.sleep(400);
            con.clear();
            
            for(intBlank = 1; intBlank <=12; intBlank++){
                con.println("");
            }
            con.println("\t\t\t\t\t\t"+"Loading"+"..."); 
            con.sleep(400);
            con.clear();
            
        }
    }
    
    //____________________________________________________________
    //Draw line  method:
    public static void linedraw(Console con){
        con.println("-----------------------------------------------------------------------------------------------------------------------");

    }
    
    
    //____________________________________________________________
    //Indentation Method for Welcome Screen
    
    public static String spaces(int intSpaces){
        String strOut = "";
        
        for(int intCount = 0; intCount < intSpaces; intCount++){
            strOut = strOut + " ";
        }
        
        return strOut;
    }
    
    
    //____________________________________________________________
    //Welcome Screen Method
    public static void welcomedraw(Console con){
        String strIndent = cptmathmain.spaces(3);
        
        con.clear();
     
     
        for(int intBlank = 1; intBlank <= 8; intBlank++){
            con.println("");
        }
        
        con.sleep(50);
        con.println(strIndent+"██      ██    ██████    ██████████  ██      ██        ██████    ██      ██  ██████████  ██████████");
        con.sleep(50);
        con.println(strIndent+"████  ████  ██      ██      ██      ██      ██      ██      ██  ██      ██      ██              ██");
        con.sleep(50);
        con.println(strIndent+"██  ██  ██  ██████████      ██      ██████████      ██      ██  ██      ██      ██            ██");
        con.sleep(50);
        con.println(strIndent+"██      ██  ██      ██      ██      ██      ██      ██    ███   ██      ██      ██          ██");
        con.sleep(50);
        con.println(strIndent+"██      ██  ██      ██      ██      ██      ██      ██████████    ██████    ██████████  ██████████");

        
       con.println("");
        con.println("\t\t\t\t" + "    E D U C A T I O N A L   G A M E");
        con.println("");
        con.println("\t\t\t\t\t" + "Press enter to start");
        con.println("");
        con.println("");
        con.println("");
        con.println("");
        con.println("");
        con.println("");

        con.println("\t\t\t\t" + "    (C) 1974 CHBZ JAVA DEVELOPMENT");
        con.println("\t\t\t\t\t" + "SOME RIGHTS RESERVED");
        con.readLine();
    }
    
    
    //____________________________________________________________
    //____________________________________________________________
    //____________________________________________________________
    //____________________________________________________________
    //____________________________________________________________
    //____________________________________________________________
    //____________________________________________________________
    //____________________________________________________________
    //____________________________________________________________
    //____________________________________________________________
    //____________________________________________________________
    //____________________________________________________________
    //____________________________________________________________
    //____________________________________________________________
    //____________________________________________________________
    //____________________________________________________________
    //____________________________________________________________
    //____________________________________________________________
    //____________________________________________________________
    //____________________________________________________________
    //____________________________________________________________
    //____________________________________________________________
    //____________________________________________________________
    // Main
    
    public static void main(String[] args){
        Console con = new Console("Math Quiz Game", 1280, 720);
                
        String strMenuChoice = "";
        
        //Draw Welcome Screen
        cptmathmain.welcomedraw(con);
        
        con.clear();
        con.println("");
        con.println("\t\t\t\t"+"Welcome! What should we call you?");
        con.print("\t\t\t\t");
        String strUsername = con.readLine();
        
        boolean boolEgg = false;
        
        if(strUsername.equalsIgnoreCase("statitan")){
            con.println("Easter egg:  You get an extra point on your next test!!");
            con.sleep(1000);
            boolEgg = true;
            System.out.println("DEBUG: Easter egg activated");
        }
        
        cptmathmain.loadinganimation(con);
        System.out.println("DEBUG: Loading Animation success");

        
        while(!strMenuChoice.equalsIgnoreCase("q")){
            con.clear();
                        
            for(int intBlank = 1; intBlank <= 7; intBlank++){
                con.println("");
            }

            con.println("\t\t\t\t\t"+"Math Quiz - Educational Game");
            con.println("");
            con.println("\t\t\t\t\t\t"+"Main Menu:");
            con.println("\t\t\t\t\t\t"+"[P]lay");
            con.println("\t\t\t\t\t\t"+"[S]cores");
            con.println("\t\t\t\t\t\t"+"[Q]uit");
            con.println("\t\t\t\t\t\t"+"[H]elp");
            con.println("\t\t\t\t\t\t"+"[?]");
            con.println("");
            con.print("\t\t\t\t\t\t");
            strMenuChoice = con.readLine();
                  
            con.clear();
            
            if(strMenuChoice.equalsIgnoreCase("s")){
                //previous scores
                
                TextInputFile Results = new TextInputFile("results.txt");
                
                int intLines = 0;
                
                while(Results.eof() == false){
                    intLines = intLines+1;
                    Results.readLine();   //To make it go through the line
                }
        
                Results.close();
                
                Results = new TextInputFile("results.txt");

                String strLine[];
                strLine = new String[3];
                
                int intLineCounter = 0;
                int intCount;
                
                while(intLineCounter<intLines-4){
                    Results.readLine();
                    intLineCounter++;
                }
                
                strLine[0] = Results.readLine();
                strLine[1] = Results.readLine();
                strLine[2] = Results.readLine();
                
                for(intCount = 0; intCount < 3; intCount++){
                    con.println(strLine[intCount]);
                    con.sleep(300);
                }
                
                System.out.println("DEBUG: Previous Scored Loaded in File");

                cptmathmain.linedraw(con);
                cptmathmain.linedraw(con);

                con.println("Press enter to continue");
                con.readLine();
            


            }else if(strMenuChoice.equalsIgnoreCase("p")){
                
                cptmathmain.linedraw(con);
                
                //Load Quiz Names Method Calling
                con.println("\t\t\t\t\t"+"Available Quizzes:");
                con.println("");
                
                String[] strQuizzes = cptmathmain.loadQuizNames();
                for(int intQuizNumber = 0; intQuizNumber < strQuizzes.length; intQuizNumber++){
                    con.println("\t\t\t\t\t"+strQuizzes[intQuizNumber]);
                }
                
                con.println("");
                con.println("\t\t\t\t\t"+"Which quiz would you like to try?");
                
                //Get the Users Selection
                con.print("\t\t\t\t\t");
                String strQuizSelection = con.readLine();
                System.out.println("DEBUG: Quiz Selected");

                
                
                //Confirm that the selection is valid:
                boolean boolQuizName = cptmathmain.ValidQuiz(strQuizSelection);
                
                while(boolQuizName == false){
                    
                    con.clear();
                    cptmathmain.linedraw(con);
                    con.println("\t\t\t\t\t"+"Invalid Selection");
                    con.println("\t\t\t\t\t"+"Try Again!");
                    con.println("");
                    
                    for(int intQuizNumber = 0; intQuizNumber < strQuizzes.length; intQuizNumber++){
                        con.println("\t\t\t\t\t"+strQuizzes[intQuizNumber]);
                    }
                    con.println("");
                    con.print("\t\t\t\t\t");
                
                    strQuizSelection = con.readLine();
                    boolQuizName = cptmathmain.ValidQuiz(strQuizSelection);

                }
                
                
                
                // Catches Quiz Questions Method
                String[][] strQuestions = cptmathmain.loadQuiz(strQuizSelection);
                System.out.println("DEBUG: Questions Loaded");

                
                // Catches Bubble Sorting Updates Questions List from Method
                cptmathmain.sorting(strQuestions, strQuestions.length);
                System.out.println("DEBUG: Questions Randomized");

                
                
                //Using play game method to call the game, and return scores
                int intScore = cptmathmain.playQuiz(con, strUsername, strQuizSelection, strQuestions, boolEgg);
                
                //Calculate percent, show results, and save results to a file for later viewing.
                
                double dblPercent = Math.round((double)(intScore*100)/strQuestions.length);
                
                cptmathmain.writeResults(con, strUsername, strQuizSelection, dblPercent);
                System.out.println("DEBUG: Results Printed to Console");

                cptmathmain.writeResultsFile(strUsername, strQuizSelection, dblPercent);
                System.out.println("DEBUG: Results Saved in File");

                
                
            }else if(strMenuChoice.equalsIgnoreCase("q")){
                cptmathmain.loadinganimation(con);
                con.println("Thank you for playing! See you next time..");
                con.sleep(1000);
                System.exit(0);
            }else if(strMenuChoice.equalsIgnoreCase("h")){
                cptmathmain.loadinganimation(con);
                con.println("This is a math quiz game! To play, return to the main menu and");
                con.sleep(800);
                con.println("press [P] to play. Answer each question to the best of your");
                con.sleep(800);
                con.println("ability. If your answer is one of the acceptable responses, ");
                con.sleep(800);
                con.println("you will gain a point. To view your scores, return to the main");
                con.sleep(800);
                con.println("menu, and press [S]. Good luck!");
                con.sleep(800);
                cptmathmain.linedraw(con);
                con.println("");
                con.println("Press enter to continue");
                con.readLine();
                System.out.println("DEBUG: (How to Play) Loaded");


                
            }else if(strMenuChoice.equalsIgnoreCase("?")){
                con.println("Why did the obtuse angle go to the beach?");
                cptmathmain.linedraw(con);
                con.println("");
                con.readLine();
                con.clear();
                con.println("Because it was over 90 degrees.");
                con.println("");
                con.println("is that funny?");
                con.readLine();

                
            }else{
                cptmathmain.loadinganimation(con);
                con.println("That is an invalid value, please try again");
                con.sleep(1500);
                System.out.println("Error: Invalid Menu Selection");

            }
            
            
        }
        
        
        
        
        
        /*
        // Catches Quiz Name Defining Method
        String[] strQuizzes = cptmathmain.loadQuizNames();
        
        // Catches Quiz Questions Method
        String strQuizSelection = con.readLine();
        String[][] strQuestions = cptmathmain.loadQuiz(strQuizSelection);
        
        con.println(strQuestions[0][0]);
        
        // Catches Bubble Sorting Updates Questions List from Method
        cptmathmain.sorting(strQuestions, strQuestions.length);
        
        // Catches Drawing Top Bar:
        cptmathmain.drawTopBar(con, strUsername, strQuizSelection, intScore, intTotal);
        */
          
        
    }
}
