/*package engine;

import java.util.List;
import java.util.Scanner;

import loader.ExcelSheetLoader;
import model.State;


import engine.MessageClassifyEngine;

public class CommandChainEngine {

    private List<State> ls;

    public CommandChainEngine() throws Exception {
        ExcelSheetLoader e = new ExcelSheetLoader();
        ls = e.ObjectCreatorTheGod();
    }

    public static void main(String[] args) {
        try {
            CommandChainEngine engine = new CommandChainEngine();
            engine.start();
        } catch (Exception ex) {
            ex.printStackTrace();
            System.err.println("Failed to run CommandChainEngine: " + ex.getMessage());
        }
    }


public void start() {
    if (ls == null || ls.isEmpty()) {
        System.out.println("No steps found.");
        return;
    }

    CommandTextModel announcer = new CommandTextModel();

   // System.out.println("check 1");
    Scanner sc = new Scanner(System.in); 
   // System.out.println("check 2");

    for (int i = 0; i < ls.size(); i++) {
        State s = ls.get(i);
       // System.out.println(s.getStepDescripition());
        String output = announcer.announceMessage(s);
        System.out.println("\n" + output);
        boolean flag = true;
        while (flag) {

            String recvMsg = sc.nextLine();

            MessageClassifyEngine messageClassifier = new MessageClassifyEngine();
            boolean errorOrNoError = messageClassifier.classifyThisMessage(recvMsg);

            if (errorOrNoError) {
                System.out.println("Thank you for your support!"+s.getActionOwner());
                flag = false;
            } else {
                System.out.println("Connecting CMS Team!");
            }
        }
    }

    System.out.println("Thankyou everyone for your Support!");
}

}
*/
package engine;

import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

import loader.ExcelSheetLoader;
import model.State;

public class CommandChainEngine {

    private List<State> ls;

    
    private BlockingQueue<String> inboundQueue =
            new LinkedBlockingQueue<>();

   
    private BlockingQueue<String> outboundQueue =
            new LinkedBlockingQueue<>();

    public CommandChainEngine() throws Exception {
        ExcelSheetLoader e = new ExcelSheetLoader();
        ls = e.ObjectCreatorTheGod();
    }


    public void receiveMessage(String msg) {
        inboundQueue.offer(msg);
    }

 
    public String getNextMessage() throws InterruptedException {
        return outboundQueue.take();
    }


    public void start() {

        if (ls == null || ls.isEmpty()) {
            outboundQueue.offer("No steps found.");
            return;
        }

        CommandTextModel announcer = new CommandTextModel();

        try {

            for (int i = 0; i < ls.size(); i++) {

                State s = ls.get(i);

              
                String output = announcer.announceMessage(s);
                outboundQueue.offer(output);

                boolean flag = true;

                while (flag) {

                  
                    String recvMsg = inboundQueue.take();

                    MessageClassifyEngine classifier =
                            new MessageClassifyEngine();

                    boolean success =
                            classifier.classifyThisMessage(recvMsg);

                    if (success) {
                                                        String message =
                                "cms".equalsIgnoreCase(s.getActionOwner())
                                    ? ""
                                    : "Thank you for your support! " + s.getActionOwner();

                            outboundQueue.offer(message);

                        flag = false;

                    } else {

                        outboundQueue.offer(
                                "Connecting CMS Team!");
                    }
                }
            }

            outboundQueue.offer(
                    "Thankyou everyone for your Support!");

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            outboundQueue.offer(
                    "Workflow engine interrupted.");
        }
    }


    public static void main(String[] args) {

        try {

            CommandChainEngine engine =
                    new CommandChainEngine();

            Thread engineThread =
                    new Thread(engine::start);

            engineThread.start();

            
            System.out.println(engine.getNextMessage());

          
            engine.receiveMessage("completed");

            System.out.println(engine.getNextMessage());

        

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

