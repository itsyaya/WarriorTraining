/**
 * Clean test for RunMovement behavior.
 * Verifies that RunMovement implements MoveBehavior correctly and returns expected output.
 */
public class RunMovementTest {
    
    private static int testCount = 0;
    private static int passCount = 0;
    
    public static void main(String[] args) {
        System.out.println("=== Running RunMovement Test Suite ===\n");
        
        testRunMovementImplementsBehavior();
        testRunMovementReturnsCorrectOutput();
        testRunMovementConsistency();
        testMultipleRunMovementInstances();
        
        // Print test summary
        System.out.println("\n=== Test Summary ===");
        System.out.println("Total Tests: " + testCount);
        System.out.println("Passed: " + passCount);
        System.out.println("Failed: " + (testCount - passCount));
        
        if (passCount == testCount) {
            System.out.println("\n✓ ALL RUN MOVEMENT TESTS PASSED!");
            System.exit(0);
        } else {
            System.out.println("\n✗ SOME RUN MOVEMENT TESTS FAILED!");
            System.exit(1);
        }
    }
    
    private static void testRunMovementImplementsBehavior() {
        try {
            Warrior.MoveBehavior runMovement = new RunMovement();
            assert runMovement != null : "RunMovement should be created successfully";
            assert runMovement instanceof Warrior.MoveBehavior : "RunMovement should implement MoveBehavior interface";
            logTest("RunMovement Implements Behavior", true);
        } catch (AssertionError e) {
            logTest("RunMovement Implements Behavior", false, e.getMessage());
        }
    }
    
    private static void testRunMovementReturnsCorrectOutput() {
        try {
            Warrior.MoveBehavior runMovement = new RunMovement();
            String result = runMovement.move();
            assert result.equals("runs swiftly") : "RunMovement should return 'runs swiftly'";
            logTest("RunMovement Returns Correct Output", true);
        } catch (AssertionError e) {
            logTest("RunMovement Returns Correct Output", false, e.getMessage());
        }
    }
    
    private static void testRunMovementConsistency() {
        try {
            Warrior.MoveBehavior runMovement = new RunMovement();
            
            // Test multiple calls return consistent results
            String result1 = runMovement.move();
            String result2 = runMovement.move();
            String result3 = runMovement.move();
            
            assert result1.equals("runs swiftly") : "First call should return 'runs swiftly'";
            assert result2.equals("runs swiftly") : "Second call should return 'runs swiftly'";
            assert result3.equals("runs swiftly") : "Third call should return 'runs swiftly'";
            assert result1.equals(result2) : "Results should be consistent across calls";
            assert result2.equals(result3) : "Results should be consistent across calls";
            
            logTest("RunMovement Consistency", true);
        } catch (AssertionError e) {
            logTest("RunMovement Consistency", false, e.getMessage());
        }
    }
    
    private static void testMultipleRunMovementInstances() {
        try {
            // Test that multiple instances behave the same way
            Warrior.MoveBehavior runMovement1 = new RunMovement();
            Warrior.MoveBehavior runMovement2 = new RunMovement();
            
            String result1 = runMovement1.move();
            String result2 = runMovement2.move();
            
            assert result1.equals("runs swiftly") : "First instance should return 'runs swiftly'";
            assert result2.equals("runs swiftly") : "Second instance should return 'runs swiftly'";
            assert result1.equals(result2) : "Multiple instances should behave identically";
            
            logTest("Multiple RunMovement Instances", true);
        } catch (AssertionError e) {
            logTest("Multiple RunMovement Instances", false, e.getMessage());
        }
    }
    
    private static void logTest(String testName, boolean passed) {
        testCount++;
        if (passed) {
            passCount++;
            System.out.println("✓ " + testName + " - PASSED");
        } else {
            System.out.println("✗ " + testName + " - FAILED");
        }
    }
    
    private static void logTest(String testName, boolean passed, String message) {
        testCount++;
        if (passed) {
            passCount++;
            System.out.println("✓ " + testName + " - PASSED");
        } else {
            System.out.println("✗ " + testName + " - FAILED: " + message);
        }
    }
}
