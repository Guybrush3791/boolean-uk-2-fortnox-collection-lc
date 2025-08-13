package booleanuk;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class MultipleMathQuiz {

    /**
     * Create a multiple choice quiz which asks the user how many maths questions they want to answer and
     * then randomly generates multiplication questions for them to answer.
     *
     * It should create two ArrayLists - one for the actual answers and one for the answers given by the user.
     *
     * When the questions are complete the program will then iterate over the two lists comparing answers and
     * awarding them points. It should then display a message which is different depending on what proportion of
     * the questions the user got correct.
     */

    public static void main(String[] args) {
        mathQuiz();
    }

    public static void mathQuiz() {

        Scanner sc = new Scanner(System.in);

        System.out.println("How many math questions do you want?");
        int qCount = sc.nextInt();

        List<Integer> machineValues = new ArrayList<>();
        List<Integer> humanValues = new ArrayList<>();

        Random rnd = new Random();
        for (int x=0;x<qCount;x++) {

            int val1 = rnd.nextInt(10);
            int val2 = rnd.nextInt(10);

            String strMul = val1 + " x " + val2;
            int machineResult = val1 * val2;

            System.out.println(strMul);
            int humanResult = sc.nextInt();

            machineValues.add(machineResult);
            humanValues.add(humanResult);
        }

        System.out.println("Machine values:\n" + machineValues);
        System.out.println("Human values:\n" + humanValues);

        int humanScore = 0;
        for (int x=0;x<qCount;x++) {

            int machineResult = machineValues.get(x);
            int humanResult = humanValues.get(x);

            if (machineResult == humanResult)
                humanScore++;
        }

        System.out.println("Score: " + humanScore + "/" + qCount);

        if (humanScore <= 0)
            System.out.println("Go back to school!");
        else if (humanScore < qCount)
            System.out.println("You can do better");
        else
            System.out.println("Very well!!");
    }
}
