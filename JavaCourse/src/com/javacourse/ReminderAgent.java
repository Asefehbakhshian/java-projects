package com.javacourse;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
 
/*
 * A very simple "document follow-up agent".
 *
 * 1. Trigger:      you run it (later: a schedule, e.g. every Monday 8 AM)
 * 2. Data (tool):  a list of deals with missing documents
 *                  (here typed in by hand; later read from SkySlope's API)
 * 3. Brain:        a large language model, called through its API,
 *                  writes a short reminder for each agent
 * 4. Approval:     the reminders are printed for a person to check
 *                  (later: sent by email only after approval)
 *
 * Before running: set an environment variable ANTHROPIC_API_KEY with your API key.
 * Run with:  java ReminderAgent.java
 */
public class ReminderAgent {
 
    // One deal that is missing documents
    record Deal(String agentName, String address, String missingDocs) {}
 
    public static void main(String[] args) throws Exception {
        // Step 2: the data. Sample deals for illustration only.
        List<Deal> deals = List.of(
            new Deal("Agent A", "123 Sample St", "signed FINTRAC form, deposit receipt"),
            new Deal("Agent B", "45 Example Ave", "amendment to the agreement")
        );
 
        // Step 1 of the brain: the instructions (the agent's "rules")
        String instructions = "You write short, polite reminder emails to real estate agents "
            + "about missing documents on their deal files. Keep it under 80 words. "
            + "Do not invent any details that are not given.";
 
        for (Deal deal : deals) {
            String task = "Agent: " + deal.agentName()
                + ". Property: " + deal.address()
                + ". Missing documents: " + deal.missingDocs() + ".";
 
            // Step 3: ask the brain
            String reminder = askModel(instructions, task);
 
            // Step 4: show it to a person for approval
            System.out.println("---- Draft for " + deal.agentName() + " (needs approval) ----");
            System.out.println(reminder);
            System.out.println();
        }
    }
 
    // Sends one request to the language model's API and returns its raw JSON answer
    static String askModel(String instructions, String task) throws Exception {
        String apiKey = System.getenv("ANTHROPIC_API_KEY");
 
        String body = "{"
            + "\"model\": \"claude-sonnet-5-5\","
            + "\"max_tokens\": 300,"
            + "\"system\": \"" + escape(instructions) + "\","
            + "\"messages\": [{\"role\": \"user\", \"content\": \"" + escape(task) + "\"}]"
            + "}";
 
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://api.anthropic.com/v1/messages"))
            .header("x-api-key", apiKey)
            .header("anthropic-version", "2023-06-01")
            .header("content-type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(body))
            .build();
 
        HttpResponse<String> response = HttpClient.newHttpClient()
            .send(request, HttpResponse.BodyHandlers.ofString());
 
        // The answer comes back as JSON; the reminder text is inside "content" -> "text".
        // A real program would use a JSON library to pull out just the text.
        return response.body();
    }
 
    // Makes text safe to put inside a JSON string
    static String escape(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
