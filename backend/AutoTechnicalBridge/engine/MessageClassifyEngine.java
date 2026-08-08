package engine;

import java.util.Arrays;
import java.util.List;

public class MessageClassifyEngine {

    private static final List<String> SUCCESS_KEYWORDS = Arrays.asList(
            "completed",
            "complete",
            "done",
            "finished",
            "success",
            "successful",
            "successfully",
            "resolved",
            "verified",
            "executed",
            "checked",
            "closed",
            "fixed",
            "working",
            "healthy",
            "confirmed",
            "yes",
            "ok",
            "okay"
    );

    private static final List<String> FAILURE_KEYWORDS = Arrays.asList(
            "not completed",
            "failed",
            "failure",
            "error",
            "issue",
            "problem",
            "unable",
            "cannot",
            "can't",
            "stuck",
            "blocked",
            "pending",
            "retry",
            "exception"
    );

    public boolean classifyThisMessage(String message) {

        if (message == null || message.trim().isEmpty()) {
            return false;
        }

        String msg = message.toLowerCase().trim();

        
        for (String failure : FAILURE_KEYWORDS) {
            if (msg.contains(failure)) {
                return false;
            }
        }

    
            for (String success : SUCCESS_KEYWORDS) {
                if (msg.contains(success)) {
                    return true;
                }
            }

            return false;

    }
}