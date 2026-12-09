package org.example;

import java.util.ArrayList;
import java.util.List;

//Represents a fitness coach who manages assigned private training sessions.

public class Coach {

    private String coachID;
    private String name;
    private List<PrivateTraining> privateTrainings;

    public Coach(String coachID, String name) {
        this.coachID = coachID;
        this.name = name;
        privateTrainings = new ArrayList<>();
    }
//Assigns a private training session to this coach.
    public void assignTraining(PrivateTraining training) {
        privateTrainings.add(training);
    }
//Retrieves a list of all unique members assigned to this coach across all their private training sessions.
    public List<Member> getAssignedMembersList() {
        List<Member> members = new ArrayList<>();

        for (int i = 0; i < privateTrainings.size(); i++) {
            Member member = privateTrainings.get(i).getMember();

            if (member != null && !members.contains(member)) {
                members.add(member);
            }
        }

        return members;
    }
//Return the coachID.
    public String getCoachID() {
        return coachID;
    }
//Return the coach name. 
    public String getName() {
        return name;
    }
}

