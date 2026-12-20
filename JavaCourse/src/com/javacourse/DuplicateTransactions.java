package com.javacourse;
import java.util.HashSet;

public class DuplicateTransactions {

    public static void main(String[] args) {

        // 1. Create a HashSet to store unique transaction IDs
        HashSet<Integer> uniqueIds = new HashSet<>();

        // 2. Transaction IDs to process
        int[] transactions = {1001, 1002, 1003, 1004, 1002, 1005, 1003, 1006, 1001};

        int duplicateCount = 0;

        // Process each transaction
        for (int i = 0; i < transactions.length; i++) {
            int id = transactions[i];

            // 3. Check whether it already exists
            if (uniqueIds.contains(id)) {
                // 5. Duplicate found
                System.out.println("WARNING: Duplicate transaction detected - ID " + id);
                duplicateCount++;
            } else {
                // 4. New transaction, add it
                uniqueIds.add(id);
                System.out.println("Transaction " + id + " processed.");
            }
        }
     // 6. Display all unique transaction IDs
        System.out.println("\nUnique transaction IDs: " + uniqueIds);

        // 7. Display the total number of unique transactions
        System.out.println("Total unique transactions: " + uniqueIds.size());

        // 8. Display the number of duplicates detected
        System.out.println("Duplicate transactions detected: " + duplicateCount);
    }
}