/**
 * Clean test for GunAttack behavior.
 * Verifies that GunAttack implements AttackBehavior correctly and returns expected output.
 */
public class GunAttackTest {
    
    private static int testCount = 0;
    private static int passCount = 0;
    
    public static void main(String[] args) {
        System.out.println("=== Running GunAttack Test Suite ===\n");
        
        testGunAttackImplementsBehavior();
        testGunAttackReturnsCorrectOutput();
        testGunAttackConsistency();
        testMultipleGunAttackInstances();
        
        // Print test summary
        System.out.println("\n=== Test Summary ===");
        System.out.println("Total Tests: " + testCount);
        System.out.println("Passed: " + passCount);
        System.out.println("Failed: " + (testCount - passCount));
        
        if (passCount == testCount) {
            System.out.println("\n✓ ALL GUN ATTACK TESTS PASSED!");
            System.exit(0);
        } else {
            System.out.println("\n✗ SOME GUN ATTACK TESTS FAILED!");
            System.exit(1);
        }
    }
    
    private static void testGunAttackImplementsBehavior() {
        try {
            Warrior.AttackBehavior gunAttack = new GunAttack();
            assert gunAttack != null : "GunAttack should be created successfully";
            assert gunAttack instanceof Warrior.AttackBehavior : "GunAttack should implement AttackBehavior interface";
            logTest("GunAttack Implements Behavior", true);
        } catch (AssertionError e) {
            logTest("GunAttack Implements Behavior", false, e.getMessage());
        }
    }
    
    private static void testGunAttackReturnsCorrectOutput() {
        try {
            Warrior.AttackBehavior gunAttack = new GunAttack();
            String result = gunAttack.attack();
            assert result.equals("Shoots a bullet") : "GunAttack should return 'Shoots a bullet'";
            logTest("GunAttack Returns Correct Output", true);
        } catch (AssertionError e) {
            logTest("GunAttack Returns Correct Output", false, e.getMessage());
        }
    }
    
    private static void testGunAttackConsistency() {
        try {
            Warrior.AttackBehavior gunAttack = new GunAttack();
            
            // Test multiple calls return consistent results
            String result1 = gunAttack.attack();
            String result2 = gunAttack.attack();
            String result3 = gunAttack.attack();
            
            assert result1.equals("Shoots a bullet") : "First call should return 'Shoots a bullet'";
            assert result2.equals("Shoots a bullet") : "Second call should return 'Shoots a bullet'";
            assert result3.equals("Shoots a bullet") : "Third call should return 'Shoots a bullet'";
            assert result1.equals(result2) : "Results should be consistent across calls";
            assert result2.equals(result3) : "Results should be consistent across calls";
            
            logTest("GunAttack Consistency", true);
        } catch (AssertionError e) {
            logTest("GunAttack Consistency", false, e.getMessage());
        }
    }
    
    private static void testMultipleGunAttackInstances() {
        try {
            // Test that multiple instances behave the same way
            Warrior.AttackBehavior gunAttack1 = new GunAttack();
            Warrior.AttackBehavior gunAttack2 = new GunAttack();
            
            String result1 = gunAttack1.attack();
            String result2 = gunAttack2.attack();
            
            assert result1.equals("Shoots a bullet") : "First instance should return 'Shoots a bullet'";
            assert result2.equals("Shoots a bullet") : "Second instance should return 'Shoots a bullet'";
            assert result1.equals(result2) : "Multiple instances should behave identically";
            
            logTest("Multiple GunAttack Instances", true);
        } catch (AssertionError e) {
            logTest("Multiple GunAttack Instances", false, e.getMessage());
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
