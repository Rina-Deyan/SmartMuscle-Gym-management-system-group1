// Reviewed
package org.example;

public class Member {

    private String memberID;
    private String name;
    private String mobileNumber;
    private boolean isActive;

    public Member(String memberID, String name,
                  String mobileNumber, boolean isActive) {
        this.memberID = memberID;
        this.name = name;
        this.mobileNumber = mobileNumber;
        this.isActive = isActive;
    }

    public String getMemberID() {
        return memberID;
    }

    public String getName() {
        return name;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public boolean isActive() {
        return isActive;
    }
// Same as isActive(), kept for clarity
    public boolean verifyActiveStatus() {
        return isActive;
    }
}
