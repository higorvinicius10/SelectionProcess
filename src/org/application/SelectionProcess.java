package org.application;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class SelectionProcess {
    public static void main(String[] args) {
//analyzeCandidate(1900.0);
//analyzeCandidate(2200.0);
//analyzeCandidate(2000.0);
        String[] candidates = {"Felipe", "Higor", "Renata", "Julia", "Paulo","Augusto"};
        for(String candidate: candidates){
            contactingCandidate(candidate);
        }
    }

    static void contactingCandidate(String candidate){
        int attemptsMade = 1;
        boolean keepTrying = true;
        boolean answered = false;

        do {
            answered = answerCall();
            keepTrying = !answered;

            if(keepTrying)
                attemptsMade++;
            else
                System.out.println("CONTACT SUCCESSFUL");

        } while(keepTrying && attemptsMade < 3);

        if(answered)
            System.out.println("We managed to contact " + candidate + " on attempt " + attemptsMade);
        else
            System.out.println("We couldn't contact " + candidate + ", maximum attempts reached: " + attemptsMade);
    }

    // helper method
    static boolean answerCall(){
        return new Random().nextInt(3) == 1;
    }

    static void printSelectedCandidates(){
        String[] candidates = {"Felipe", "Higor", "Renata", "Julia", "Paulo","Augusto"};

        for(int index = 0; index < candidates.length; index++){
            System.out.println("The candidate at position " + (index+1) + " is " + candidates[index]);
        }
    }

    static void selectCandidates() {
        String[] candidates = {"Felipe", "Higor", "Renata", "Julia", "Paulo", "Augusto", "Monica", "Mirella"};

        int selectedCandidates = 0;
        int currentCandidate = 0;
        double baseSalary = 2000.0;

        while (selectedCandidates < 5) {
            String candidate = candidates[currentCandidate];
            double desiredSalary = desiredSalary();
        }
    }

    static double desiredSalary(){
        return ThreadLocalRandom.current().nextDouble(1800, 2200);
    }

    static void analyzeCandidate(double desiredSalary) {
        double baseSalary = 2000.0;

        if (baseSalary > desiredSalary) {
            System.out.println("CALL THE CANDIDATE");
        } else if (baseSalary == desiredSalary) {
            System.out.println("CALL THE CANDIDATE WITH A COUNTER OFFER");
        } else {
            System.out.println("WAITING FOR OTHER CANDIDATES RESULTS");
        }
    }
}