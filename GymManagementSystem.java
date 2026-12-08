package org.example;
/*
This class if for defining the core functions of our system:
Func.1: apply discount to the base price of selected subscription plan
Func.2: Convert member subscription to a one-day visit upon cancellation if condition satisfied & then calculate the refund
Func.3: Calculate the total cost of a private training package.
Func.4: Retrieve assigned private training members by coach ID.
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
public class GymManagementSystem {

    //----------------------------------------------Function #1--------------------------------------------------//
    //Req.3 :The system shall apply the eligible discount percentage to the base price of the selected 1-month, 2-month, or 3-month subscription plan.
    public double calculateSubscriptionPrice(int months, double basePrice, double discountPercent) {
        if (months != 1 && months != 2 && months != 3) {
            throw new IllegalArgumentException("Subscription plan must be 1, 2, or 3 months.");
        }
        if (basePrice < 0 || discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Invalid base price or discount percentage.");
        }
        double discountAmount = basePrice * (discountPercent / 100.0);
        return basePrice - discountAmount;
    }

    //----------------------------------------------------------------------------------------------------------//
    //----------------------------------------------Function #2--------------------------------------------------//
    //Req.5: The system shall convert an active subscription to a one-day visit upon cancellation if the request occurs within 24 hours of the initial registration.
    //Req.6: The system shall calculate the refund amount by deducting the 30 SR one-day visit fee from the original subscription payment amount.
    public double calculateRefund(double originalPayment, boolean within24Hours) {
        double oneDayVisitPrice = 30;
        if (!within24Hours) {
            return 0.0;
        }
        if (originalPayment < oneDayVisitPrice) {
            throw new IllegalArgumentException("Original payment cannot be less than the 30 SR fee.");
        }
        return originalPayment - oneDayVisitPrice;
    }

    //----------------------------------------------------------------------------------------------------------//
    //----------------------------------------------Function #3--------------------------------------------------//
    // Req.9: Calculate the total cost of a private training package.
    public double calculatePrivateTrainingCost(int weeklySessions) {
        PrivateTraining training = new PrivateTraining(weeklySessions);
        return training.calculateCost();
    }

    //----------------------------------------------------------------------------------------------------------//
    //----------------------------------------------Function #4--------------------------------------------------//
    // Req.11: Retrieve assigned private training members by coach ID.
    public List<Member> getAssignedMembersList(String coachID, List<Coach> coaches) {
        for (int i = 0; i < coaches.size(); i++) {
            if (coaches.get(i).getCoachID().equals(coachID)) {
                return coaches.get(i).getAssignedMembersList();
            }
        }
        throw new IllegalArgumentException("Coach ID not found.");
    }

    //----------------------------------------------------------------------------------------------------------//
    //-----------------------------------------Input File Method (Multiple Lines)--------------------------------//
    public List<Double> calculateSubscriptionPricesFromFile(String inputFilePath) throws IOException {
        List<Double> finalPrices = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                int months = Integer.parseInt(parts[0].trim());
                double basePrice = Double.parseDouble(parts[1].trim());
                double discountPercent = Double.parseDouble(parts[2].trim());

                finalPrices.add(calculateSubscriptionPrice(months, basePrice, discountPercent));
            }
        }

        if (finalPrices.isEmpty()) {
            throw new IllegalArgumentException("Input file is empty.");
        }

        return finalPrices;
    }

    //-----------------------------------------Output File Method------------------------------------------------//
    public void saveAssignedMembersToFile(String coachID, List<Coach> coaches, String outputFilePath) throws IOException {
        List<Member> assignedMembers = getAssignedMembersList(coachID, coaches);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFilePath))) {
            writer.write("Coach ID: " + coachID);
            writer.newLine();
            for (Member m : assignedMembers) {
                writer.write(m.getMemberID() + " - " + m.getName() + " (" + m.getMobileNumber() + ")");
                writer.newLine();
            }
        }
    }
}