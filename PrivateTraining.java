package com.mycompany.gymmanagementsystem;

public class PrivateTraining {

    private int weeklySessions;
    private double totalCost;
    private Member member;
    private String coachID;

    public PrivateTraining(int weeklySessions, Member member, String coachID) {
        this.weeklySessions = weeklySessions;
        this.member = member;
        this.coachID = coachID;
    }

    public PrivateTraining(int weeklySessions) {
        this.weeklySessions = weeklySessions;
        this.member = null;
        this.coachID = null;
    }

    public double calculateCost() {
        if (weeklySessions == 2) {
            totalCost = 800.0;
        } else if (weeklySessions == 3) {
            totalCost = 1000.0;
        } else {
            throw new IllegalArgumentException(
                    "Weekly sessions must be 2 or 3."
            );
        }

        return totalCost;
    }

    public int getWeeklySessions() {
        return weeklySessions;
    }

    public Member getMember() {
        return member;
    }

    public String getCoachID() {
        return coachID;
    }

    public double getTotalCost() {
        return totalCost;
    }
}
