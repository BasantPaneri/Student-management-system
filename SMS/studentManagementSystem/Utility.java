package SMS.studentManagementSystem;

import java.util.Scanner;

class Utility{
    
    static Scanner sc = new Scanner(System.in);
    public static Scanner getScannerForInput(){
        return sc; 
    }

    // static void printCurrentLine() {
    //     StackTraceElement element =
    //             Thread.currentThread().getStackTrace()[2];

    //     System.out.println(
    //             "Class: " + element.getClassName() +
    //             ", Method: " + element.getMethodName() +
    //             ", Line: " + element.getLineNumber()
    //     );
    // }

    static String printCurrentLine() {
        StackTraceElement element =
                Thread.currentThread().getStackTrace()[2];
        String lineInfo = "Class: " + element.getClassName() +", Method: " + element.getMethodName() +", Line: " + element.getLineNumber();
        return lineInfo;
    }

    // Will be used for taking Integer type input
    public static int getIntInput(){
        Scanner sc = getScannerForInput();
        int a = 0;
        LOG.info(printCurrentLine(), "Please Enter Int Value :");
        try {
            a = sc.nextInt();
        } catch (Exception e) {
            // printCurrentLine();
            LOG.error(printCurrentLine(), "invalid input default value 0 returned.....");
            e.printStackTrace();
        }
        return a;
    }

    public static double getDoubleInput(){
        Scanner sc = getScannerForInput();
        double a  = 0;
        LOG.info(printCurrentLine(), "Please Enter Double Value :");
        try {
            a = sc.nextDouble();
        } catch (Exception e ) {
            LOG.error(printCurrentLine(), "invalid input default double value 0.0 returned.....");
            e.printStackTrace();
        }
         return a;
    }

    public static String getStringInput(String value){
        Scanner sc = getScannerForInput();
        String a = null;
        LOG.info(printCurrentLine(), "Please Enter "+ value +" :");
        try {
            a = sc.nextLine();
        } catch (Exception e) {
            LOG.error(printCurrentLine(),"invalid input default value null returned.....");
            e.printStackTrace();
        }
        return a;
    }   

    public static void lineEater(){
        Scanner sc = getScannerForInput();
        try {
            sc.nextLine();
        } catch (Exception e) {
            LOG.error(printCurrentLine(),"invalid input default value null returned.....");
            e.printStackTrace();
        }
    }
}