package org.example;

import java.util.ArrayList;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.io.*;
import java.nio.file.*;

public class GymManagementSystemTest {

    //------------------------Creating Instance of GymManagementSystem Class--------------------------------------------//

    public GymManagementSystem instance;
    @Before
    public void setUp(){
        instance = new GymManagementSystem();
    }
    //----------------------------------------------Testing Function #1--------------------------------------------------//

    @Test
    public void testCalculateSubscriptionPriceValid() {
        double result = instance.calculateSubscriptionPrice(3, 600.0, 10.0);
        assertEquals(540.0, result, 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalculateSubscriptionPriceInvalidPlan() {
        instance.calculateSubscriptionPrice(5, 600.0, 10.0);
    }

    //----------------------------------------------Testing Function #2--------------------------------------------------//

    @Test
    public void testCalculateRefundWithin24H() {
        double result = instance.calculateRefund(300.0, true);
        assertEquals(270.0, result, 0.001);
        assertTrue(result > 0);
    }

    @Test
    public void testCalculateRefundAfter24H() {
        double result = instance.calculateRefund(300.0, false);
        assertEquals(0.0, result, 0.001);
    }

    //----------------------------------------------Testing Function #3--------------------------------------------------//

    @Test
    public void testCalculatePrivateTrainingCost_TwoSessions() {
        double result = instance.calculatePrivateTrainingCost(2);
        assertEquals(800.0, result, 0.001);
    }

    @Test
    public void testCalculatePrivateTrainingCost_ThreeSessions() {
        double result = instance.calculatePrivateTrainingCost(3);
        assertEquals(1000.0, result, 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalculatePrivateTrainingCost_InvalidSessions() {
        instance.calculatePrivateTrainingCost(1);
    }

    //----------------------------------------------Testing Function #4--------------------------------------------------//

    @Test
    public void testGetAssignedMembersList() {
        Member member1 = new Member("M101", "Ahmed", "0501234567", true);
        Member member2 = new Member("M102", "Ali", "0507654321", true);

        Coach coach1 = new Coach("C101", "Khalid");
        Coach coach2 = new Coach("C102", "Omar");

        coach1.assignTraining(new PrivateTraining(2, member1, "C101"));
        coach2.assignTraining(new PrivateTraining(3, member2, "C102"));

        List<Coach> coaches = new ArrayList<>();
        coaches.add(coach1);
        coaches.add(coach2);

        List<Member> result = instance.getAssignedMembersList("C101", coaches);

        assertEquals(1, result.size());
        assertEquals("M101", result.get(0).getMemberID());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetAssignedMembersList_InvalidCoachID() {
        List<Coach> coaches = new ArrayList<>();
        coaches.add(new Coach("C101", "Khalid"));
        instance.getAssignedMembersList("C999", coaches);
    }

    //-----------------------------------------Testing Input & Output Files----------------------------------------------//

    @Test
    public void testCalculateSubscriptionPricesFromFile() throws Exception {
        File inputFile = new File("test_subscription_input.txt");
        try (FileWriter fw = new FileWriter(inputFile)) {
            fw.write("1,250.0,0.0\n");
            fw.write("2,450.0,5.0\n");
            fw.write("3,600.0,10.0\n");
            fw.write("3,600.0,15.0\n");
            fw.write("2,450.0,20.0\n");
        }

        List<Double> results = instance.calculateSubscriptionPricesFromFile(inputFile.getPath());

        assertEquals(5, results.size());
        assertEquals(250.0, results.get(0), 0.001);
        assertEquals(427.5, results.get(1), 0.001);
        assertEquals(540.0, results.get(2), 0.001);
        assertEquals(510.0, results.get(3), 0.001);
        assertEquals(360.0, results.get(4), 0.001);

        inputFile.delete();
    }
}