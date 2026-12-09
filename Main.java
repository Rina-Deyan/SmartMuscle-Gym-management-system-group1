package org.example;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        GymManagementSystem gym = new GymManagementSystem();

        try {
            // 1. Create sample input file with 5 lines (months, basePrice, discountPercent)
            String inputFilePath = "subscription_input.txt";
            try (FileWriter writer = new FileWriter(inputFilePath)) {
                writer.write("1,250.0,0.0\n");
                writer.write("2,450.0,5.0\n");
                writer.write("3,600.0,10.0\n");
                writer.write("3,600.0,15.0\n");
                writer.write("2,450.0,20.0\n");
            }

            // Call Function #1 (direct and from 5-line input file)
            double directPrice = gym.calculateSubscriptionPrice(3, 600.0, 10.0);
            List<Double> filePrices = gym.calculateSubscriptionPricesFromFile(inputFilePath);

            System.out.println("Function #1 - Subscription Price (Direct): " + directPrice + " SR");
            System.out.println("Function #1 - Subscription Prices (From 5-Line Input File):");
            for (int i = 0; i < filePrices.size(); i++) {
                System.out.println("  Line " + (i + 1) + ": " + filePrices.get(i) + " SR");
            }

            // 2. Call Function #2 (24-hour cancellation refund)
            double refundWithin24h = gym.calculateRefund(300.0, true);
            double refundAfter24h = gym.calculateRefund(300.0, false);
            System.out.println("Function #2 - Refund (Within 24h): " + refundWithin24h + " SR");
            System.out.println("Function #2 - Refund (After 24h): " + refundAfter24h + " SR");

            // 3. Call Function #3 (Private training package cost)
            double twoSessionsCost = gym.calculatePrivateTrainingCost(2);
            double threeSessionsCost = gym.calculatePrivateTrainingCost(3);
            System.out.println("Function #3 - Private Training (2 sessions/week): " + twoSessionsCost + " SR");
            System.out.println("Function #3 - Private Training (3 sessions/week): " + threeSessionsCost + " SR");

            // 4. Call Function #4 (Retrieve assigned members & save to output file)
            Member m1 = new Member("M101", "Ahmed", "0501234567", true);
            Member m2 = new Member("M102", "Ali", "0507654321", true);

            Coach c1 = new Coach("C101", "Khalid");
            c1.assignTraining(new PrivateTraining(2, m1, "C101"));
            c1.assignTraining(new PrivateTraining(3, m2, "C101"));

            List<Coach> coaches = new ArrayList<>();
            coaches.add(c1);

            List<Member> assigned = gym.getAssignedMembersList("C101", coaches);
            System.out.println("Function #4 - Assigned Members Count for C101: " + assigned.size());

            String outputFilePath = "coach_roster_output.txt";
            gym.saveAssignedMembersToFile("C101", coaches, outputFilePath);
            System.out.println("Output File Saved Successfully: " + outputFilePath);

        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
