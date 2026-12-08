package com.mycompany.gymmanagementsystem;

import java.util.ArrayList;
import java.util.List;

public class Coach {

    private String coachID;
    private String name;
    private List<PrivateTraining> privateTrainings;

    public Coach(String coachID, String name) {
        this.coachID = coachID;
        this.name = name;
        privateTrainings = new ArrayList<>();
    }

    public void assignTraining(PrivateTraining training) {
        privateTrainings.add(training);
    }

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

    public String getCoachID() {
        return coachID;
    }

    public String getName() {
        return name;
    }
}
