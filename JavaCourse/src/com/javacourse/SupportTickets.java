package com.javacourse;
import java.util.LinkedList;
import java.util.Queue;
public class SupportTickets {
    public static void main(String[] args) {
        // 1. Create a Queue<String> using LinkedList
        Queue<String> tickets = new LinkedList<>();
        // 2. Add the support tickets
        tickets.add("Ticket-101");
        tickets.add("Ticket-102");
        tickets.add("Ticket-103");
        tickets.add("Ticket-104");
        tickets.add("Ticket-105");
        // 3. Display the current ticket queue
        System.out.println("Current Ticket Queue: " + tickets);
        // 4. Process the first two tickets using poll()
        System.out.println("Processing: " + tickets.poll());
        System.out.println("Processing: " + tickets.poll());
        System.out.println("Queue after processing: " + tickets);
        // 5. Add two new tickets
        tickets.add("Ticket-106");
        tickets.add("Ticket-107");
        System.out.println("Updated Ticket Queue: " + tickets);
     // 6. Display the next ticket using peek()
        System.out.println("Next ticket: " + tickets.peek());

        // 7. Check whether Ticket-104 exists using contains()
        if (tickets.contains("Ticket-104")) {
            System.out.println("Ticket-104 is in the queue.");
        } else {
            System.out.println("Ticket-104 is not in the queue.");
        }

        // 8. Display all pending tickets
        System.out.println("Pending tickets:");
        for (String ticket : tickets) {
            System.out.println(ticket);
        }

        // 9. Display the total number of pending tickets
        System.out.println("Total pending tickets: " + tickets.size());
    }
}