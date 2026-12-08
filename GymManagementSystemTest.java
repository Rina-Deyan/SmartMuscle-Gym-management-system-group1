package com.mycompany.gymmanagementsystem;

import java.util.ArrayList;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class GymManagementSystemTest {

    private GymManagementSystem instance;

    public GymManagementSystemTest() {
    }

    @Before
    public void setUp() {
        instance = new GymManagementSystem();
    }
//Testing Function 1
    @Test //Normal flow for Func.1
    public void testCalculateSubscriptionPriceValid() {
        int months = 3;
        double basePrice = 600.0;
        double discount = 10.0;
        double expectedResult = 540.0;
        double result = instance.calculateSubscriptionPrice(months, basePrice, discount);

        assertEquals(expectedResult, result, 0.001);
    }

    @Test(expected = IllegalArgumentException.class) //Abnormal flow for Func.1
    public void testCalculateSubscriptionPriceInvalidPlan() {
        instance.calculateSubscriptionPrice(5, 600.0, 10.0);
    }
//Testing Funcion 2
    @Test //Normal flow for Func.2 (if within 24hours)
    public void testCalculateRefundWithin24H() {
        double originalPayment = 300.0;
        boolean within24Hours = true;
        double expectedResult = 270.0;
        double result = instance.calculateRefund(originalPayment, within24Hours);
        
        assertEquals(expectedResult, result, 0.001);
        assertTrue(result > 0);
    }

    @Test//Normal flow for Func.2 (if after 24hours)
    public void testCalculateRefundAfter24H() {
        double originalPayment = 300.0;
        boolean within24Hours = false;
        double expectedResult = 0.0;
        double result = instance.calculateRefund(originalPayment, within24Hours);

        assertEquals(expectedResult, result, 0.001);
    }
//Testing Function 3
    @Test //Normal flow for Func.3 (2 sessions per week)
    public void testCalculatePrivateTrainingCost_TwoSessions() {
        double result = instance.calculatePrivateTrainingCost(2);

        assertEquals(800.0, result, 0.001);
    }
    
    @Test //Normal flow for Func.3 (3 sessions per week)
    public void testCalculatePrivateTrainingCost_ThreeSessions() {
        double result = instance.calculatePrivateTrainingCost(3);

        assertEquals(1000.0, result, 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    //Abnormal flow for Func.3 (invalid number of sessions)
    public void testCalculatePrivateTrainingCost_InvalidSessions() {
        instance.calculatePrivateTrainingCost(1);
    }
//Testing Function 4
    @Test //Normal flow for Func.4 (valid coach ID)
    public void testGetAssignedMembersList() {
        Member member1 = new Member(
                "M101", "Ahmed", "0501234567", true
        );
        Member member2 = new Member(
                "M102", "Ali", "0507654321", true
        );
        Coach coach1 = new Coach("C101", "Khalid");
        Coach coach2 = new Coach("C102", "Omar");

        PrivateTraining training1
                = new PrivateTraining(2, member1, "C101");

        PrivateTraining training2
                = new PrivateTraining(3, member2, "C102");

        coach1.assignTraining(training1);
        coach2.assignTraining(training2);

        List<Coach> coaches = new ArrayList<>();
        coaches.add(coach1);
        coaches.add(coach2);

        List<Member> result
                = instance.getAssignedMembersList("C101", coaches);

        assertEquals(1, result.size());
        assertEquals("M101", result.get(0).getMemberID());
    }

    @Test(expected = IllegalArgumentException.class)
    //Abnormal flow for Func.4 (invalid coach ID)
    public void testGetAssignedMembersList_InvalidCoachID() {
        List<Coach> coaches = new ArrayList<>();

        Coach coach = new Coach("C101", "Khalid");
        coaches.add(coach);

        instance.getAssignedMembersList("C999", coaches);
    }

}
