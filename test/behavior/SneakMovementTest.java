/**
 * Clean test for SneakMovement behavior.
 * Verifies that SneakMovement implements MoveBehavior correctly and returns expected output.
 */
public class SneakMovementTest {
    
    private static int testCount = 0;
    private static int passCount = 0;
    
    public static void main(String[] args) {
        System.out.println("=== Running SneakMovement Test Suite ===\n");
        
        testSneakMovementImplementsBehavior();
        testSneakMovementReturnsCorrectOutput();
        testSneakMovementConsistency();
        testMultipleSneakMovementInstances();
        
        // Print test summary
        System.out.println("\n=== Test Summary ===");
        System.out.println("Total Tests: " + testCount);
        System.out.println("Passed: " + passCount);
        System.out.println("Failed: " + (testCount - passCount));
        
        if (passCount == testCount) {
            System.out.println("\n✓ ALL SNEAK MOVEMENT TESTS PASSED!");
            System.exit(0);
        } else {
            System.out.println("\n✗ SOME SNEAK MOVEMENT TESTS FAILED!");
            System.exit(1);
        }
    }
    
    private static void testSneakMovementImplementsBehavior() {
        try {
            Warrior.MoveBehavior sneakMovement = new SneakMovement();
            assert sneakMovement != null : "SneakMovement should be created successfully";
            assert sneakMovement instanceof Warrior.MoveBehavior : "SneakMovement should implement MoveBehavior interface";
            logTest("SneakMovement Implements Behavior", true);
        } catch (AssertionError e) {
            logTest("SneakMovement Implements Behavior", false, e.getMessage());
        }
    }
    
    private static void testSneakMovementReturnsCorrectOutput() {
        try {
            Warrior.MoveBehavior sneakMovement = new SneakMovement();
            String result = sneakMovement.move();
            assert result.equals("Sneaks Quietly") : "SneakMovement should return 'Sneaks Quietly'";
            logTest("SneakMovement Returns Correct Output", true);
        } catch (AssertionError e) {
            logTest("SneakMovement Returns Correct Output", false, e.getMessage());
        }
    }
    
    private static void testSneakMovementConsistency() {
        try {
            Warrior.MoveBehavior sneakMovement = new SneakMovement();
            
            // Test multiple calls return consistent results
            String result1 = sneakMovement.move();
            String result2 = sneakMovement.move();
            String result3 = sneakMovement.move();
            
            assert result1.equals("Sneaks Quietly") : "First call should return 'Sneaks Quietly'";
            assert result2.equals("Sneaks Quietly") : "Second call should return 'Sneaks Quietly'";
            assert result3.equals("Sneaks Quietly") : "Third call should return 'Sneaks Quietly'";
            assert result1.equals(result2) : "Results should be consistent across calls";
            assert result2.equals(result3) : "Results should be consistent across calls";
            
            logTest("SneakMovement Consistency", true);
        } catch (AssertionError e) {
            logTest("SneakMovement Consistency", false, e.getMessage());
        }
    }
    
    private static void testMultipleSneakMovementInstances() {
        try {
            // Test that multiple instances behave the same way
            Warrior.MoveBehavior sneakMovement1 = new SneakMovement();
            Warrior.MoveBehavior sneakMovement2 = new SneakMovement();
            
            String result1 = sneakMovement1.move();
            String result2 = sneakMovement2.move();
            
            assert result1.equals("Sneaks Quietly") : "First instance should return 'Sneaks Quietly'";
            assert result2.equals("Sneaks Quietly") : "Second instance should return 'Sneaks Quietly'";
            assert result1.equals(result2) : "Multiple instances should behave identically";
            
            logTest("Multiple SneakMovement Instances", true);
        } catch (AssertionError e) {
            logTest("Multiple SneakMovement Instances", false, e.getMessage());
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
