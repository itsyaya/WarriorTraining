/**
 * Clean test for SwardAttack behavior.
 * Verifies that SwardAttack implements AttackBehavior correctly and returns expected output.
 */
public class SwardAttackTest {
    
    private static int testCount = 0;
    private static int passCount = 0;
    
    public static void main(String[] args) {
        System.out.println("=== Running SwardAttack Test Suite ===\n");
        
        testSwardAttackImplementsBehavior();
        testSwardAttackReturnsCorrectOutput();
        testSwardAttackConsistency();
        testMultipleSwardAttackInstances();
        
        // Print test summary
        System.out.println("\n=== Test Summary ===");
        System.out.println("Total Tests: " + testCount);
        System.out.println("Passed: " + passCount);
        System.out.println("Failed: " + (testCount - passCount));
        
        if (passCount == testCount) {
            System.out.println("\n✓ ALL SWORD ATTACK TESTS PASSED!");
            System.exit(0);
        } else {
            System.out.println("\n✗ SOME SWORD ATTACK TESTS FAILED!");
            System.exit(1);
        }
    }
    
    private static void testSwardAttackImplementsBehavior() {
        try {
            Warrior.AttackBehavior swordAttack = new SwardAttack();
            assert swordAttack != null : "SwardAttack should be created successfully";
            assert swordAttack instanceof Warrior.AttackBehavior : "SwardAttack should implement AttackBehavior interface";
            logTest("SwardAttack Implements Behavior", true);
        } catch (AssertionError e) {
            logTest("SwardAttack Implements Behavior", false, e.getMessage());
        }
    }
    
    private static void testSwardAttackReturnsCorrectOutput() {
        try {
            Warrior.AttackBehavior swordAttack = new SwardAttack();
            String result = swordAttack.attack();
            assert result.equals("slashes with sword") : "SwardAttack should return 'slashes with sword'";
            logTest("SwardAttack Returns Correct Output", true);
        } catch (AssertionError e) {
            logTest("SwardAttack Returns Correct Output", false, e.getMessage());
        }
    }
    
    private static void testSwardAttackConsistency() {
        try {
            Warrior.AttackBehavior swordAttack = new SwardAttack();
            
            // Test multiple calls return consistent results
            String result1 = swordAttack.attack();
            String result2 = swordAttack.attack();
            String result3 = swordAttack.attack();
            
            assert result1.equals("slashes with sword") : "First call should return 'slashes with sword'";
            assert result2.equals("slashes with sword") : "Second call should return 'slashes with sword'";
            assert result3.equals("slashes with sword") : "Third call should return 'slashes with sword'";
            assert result1.equals(result2) : "Results should be consistent across calls";
            assert result2.equals(result3) : "Results should be consistent across calls";
            
            logTest("SwardAttack Consistency", true);
        } catch (AssertionError e) {
            logTest("SwardAttack Consistency", false, e.getMessage());
        }
    }
    
    private static void testMultipleSwardAttackInstances() {
        try {
            // Test that multiple instances behave the same way
            Warrior.AttackBehavior swordAttack1 = new SwardAttack();
            Warrior.AttackBehavior swordAttack2 = new SwardAttack();
            
            String result1 = swordAttack1.attack();
            String result2 = swordAttack2.attack();
            
            assert result1.equals("slashes with sword") : "First instance should return 'slashes with sword'";
            assert result2.equals("slashes with sword") : "Second instance should return 'slashes with sword'";
            assert result1.equals(result2) : "Multiple instances should behave identically";
            
            logTest("Multiple SwardAttack Instances", true);
        } catch (AssertionError e) {
            logTest("Multiple SwardAttack Instances", false, e.getMessage());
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
