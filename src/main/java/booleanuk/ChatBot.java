package booleanuk;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class ChatBot {
    List<String> conversationLog = new ArrayList<>();
    Scanner input = new Scanner(System.in);
    String[] responses = {"That's interesting, please continue.", "Interesting, what makes you think that?",
            "Please expand on that point?", "Why do you think that?", "Are there any other possibilities?"};
    Random randomiser = new Random();

    public static void main(String[] args) {

        ChatBot cb = new ChatBot();
        cb.chat();
    }

    public void chat() {
        String userInput = "";
        String output = "";
        do {
            output = this.responses[randomiser.nextInt(this.responses.length)];
            System.out.println(output);
            this.conversationLog.add(output);
            userInput = this.input.nextLine();
            this.conversationLog.add(userInput);
        } while (!userInput.toLowerCase().equals("q"));
        this.conversationLog.remove(this.conversationLog.size()-1);


        System.out.println();
        System.out.println("Conversation as follows");
        System.out.println();
        for (String theOutput : this.conversationLog) {
            System.out.println(theOutput);
        }
    }
}
