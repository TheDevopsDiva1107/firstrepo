package engine;

import model.State;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public final class CommandTextModel {


    public String announceMessage(State s)
    {
          String announceText = "";
        if (s.getStepDescripition().contains("Send out communication mail")) {
            announceText =
                    "Hi Everyone, the full backup of all servers has been successfully completed and NOC alerts have been suppressed. "
                    + "As planned, we will commence the activity at " + s.getPlannedEndDateAndTime();
            return announceText;
        }
        else if (s.getStepDescripition().contains("Jobs to be kept on hold")) {
            announceText = s.getActionOwner() + ", can you please put jobs on hold.";
            return announceText;
        }
        else {
            String normalizedText = preprocessing(s);
            String greetingText = greetText_1();
            String actionText = actionText_2(normalizedText);
            String serverText = serverText_3(normalizedText);

            announceText = String.format(greetingText, s.getActionOwner(), actionText, serverText);
            return announceText;
        }
    }


    public String preprocessing(State s)
    {
        String normalizeText = s.getStepDescripition();
        normalizeText = removeAllSplCharacters(normalizeText);
        return normalizeText;
    }

    public String removeAllSplCharacters(String text)
    {
        if (text == null) return "";
       
        text = text.replaceAll("[\\t\\n\\r]+", " "); 
        return text.trim();
    }

  

    public String greetText_1() {
        List<String> lisOfGreetingMessages = Arrays.asList(
                "Hi %s, can you please %s%s",
                "Hello %s, could you kindly %s%s",
                "Hi %s, please %s%s",
                "Hello %s, request you to %s%s",
                "Hey %s, could you please %s%s",
                "Hi %s, please proceed to %s%s"
        );

        Random rand = new Random();
        int randomIndex = rand.nextInt(lisOfGreetingMessages.size());
        return lisOfGreetingMessages.get(randomIndex);
    }


    public String actionText_2(String normalizedText)
    {
        String actionText = "";

        Pattern p = Pattern.compile("(stop|start|take|check|perform|initiate|patch|upgrade)[^:]*",
                Pattern.CASE_INSENSITIVE);
        Matcher m = p.matcher(normalizedText);

        if (m.find()) {
            actionText = m.group().trim().toLowerCase();
        }

       
        actionText = actionText
                .replaceAll("stop application", "stop the application services")
                .replaceAll("start application", "start the application services")
                .replaceAll("take snapshot", "take a snapshot")
                .replaceAll("perform application hc", "perform application health checks")
                .replaceAll("perform health checks", "perform health checks")
                .replaceAll("patch and upgrade the servers", "patch and upgrade the servers")
                .replaceAll("initiate full backup", "initiate a full backup")
                .replaceAll("stop db services", "stop the DB services")
                .replaceAll("start db services", "start the DB services");

        return actionText;
    }   

    public String serverText_3(String normalizedText)
    {
        Pattern p = Pattern.compile("(sul\\d+gbmv\\d+)", Pattern.CASE_INSENSITIVE);
        Matcher m = p.matcher(normalizedText);

        List<String> servers = new ArrayList<>();

        while (m.find()) {
            servers.add(m.group());
        }

        if (!servers.isEmpty()) {
            return " on the servers " + String.join(", ", servers);
        }

        return "";
    }
    /*
    private boolean serverNameExists(String normalizedText)
    {
        return normalizedText.matches(".*sul\\d+gbmv\\d+.*");
    }*/
   
        /*/
    public String reply( State step )
    {
        String reply="";
        String stepDescription = step.getStepDescripition();
        stepDescription = stepDescription.toLowerCase();
        if(stepDescription.contains("application stop"))
        {
            String serverFetch = stepDescription.contains("sul");
        }
        return "";
    }
        */
}
