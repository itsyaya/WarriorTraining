/**
 * Clean, comprehensive test suite for the Warrior class.
 * Uses basic Java assertions for maximum compatibility.
 * Tests the Strategy pattern implementation with AttackBehavior and MoveBehavior.
 */
public class WarriorTest {
    
    private static int testCount = 0;
    private static int passCount = 0;
    
    public static void main(String[] args) {
        System.out.println("=== Running Warrior Test Suite ===\n");
        
        // Setup test data
        Warrior.AttackBehavior gunAttack = new GunAttack();
        Warrior.AttackBehavior swordAttack = new SwardAttack();
        Warrior.MoveBehavior runMovement = new RunMovement();
        Warrior.MoveBehavior sneakMovement = new SneakMovement();
        
        // Run all tests
        testWarriorConstructor(gunAttack, runMovement);
        testAttackWithGunBehavior(gunAttack, runMovement);
        testAttackWithSwordBehavior(swordAttack, runMovement);
        testMoveWithRunBehavior(gunAttack, runMovement);
        testMoveWithSneakBehavior(gunAttack, sneakMovement);
        testSetAttackBehavior(gunAttack, swordAttack, runMovement);
        testSetMoveBehavior(gunAttack, runMovement, sneakMovement);
        testAllBehaviorCombinations(gunAttack, swordAttack, runMovement, sneakMovement);
        testMultipleBehaviorChanges(gunAttack, swordAttack, runMovement, sneakMovement);
        testStateIndependence(gunAttack, swordAttack, runMovement, sneakMovement);
        
        // Print test summary
        System.out.println("\n=== Test Summary ===");
        System.out.println("Total Tests: " + testCount);
        System.out.println("Passed: " + passCount);
        System.out.println("Failed: " + (testCount - passCount));
        
        if (passCount == testCount) {
            System.out.println("\n✓ ALL TESTS PASSED!");
            System.exit(0);
        } else {
            System.out.println("\n✗ SOME TESTS FAILED!");
            System.exit(1);
        }
    }
    
    private static void testWarriorConstructor(Warrior.AttackBehavior gunAttack, Warrior.MoveBehavior runMovement) {
        try {
            Warrior warrior = new Warrior(gunAttack, runMovement);
            assert warrior != null : "Warrior should be created successfully";
            logTest("Warrior Constructor", true);
        } catch (AssertionError e) {
            logTest("Warrior Constructor", false, e.getMessage());
        }
    }
    
    private static void testAttackWithGunBehavior(Warrior.AttackBehavior gunAttack, Warrior.MoveBehavior runMovement) {
        try {
            Warrior warrior = new Warrior(gunAttack, runMovement);
            String result = warrior.attack();
            assert result.equals("Shoots a bullet") : "Attack should return 'Shoots a bullet' for GunAttack";
            logTest("Attack with Gun Behavior", true);
        } catch (AssertionError e) {
            logTest("Attack with Gun Behavior", false, e.getMessage());
        }
    }
    
    private static void testAttackWithSwordBehavior(Warrior.AttackBehavior swordAttack, Warrior.MoveBehavior runMovement) {
        try {
            Warrior warrior = new Warrior(swordAttack, runMovement);
            String result = warrior.attack();
            assert result.equals("slashes with sword") : "Attack should return 'slashes with sword' for SwordAttack";
            logTest("Attack with Sword Behavior", true);
        } catch (AssertionError e) {
            logTest("Attack with Sword Behavior", false, e.getMessage());
        }
    }
    
    private static void testMoveWithRunBehavior(Warrior.AttackBehavior gunAttack, Warrior.MoveBehavior runMovement) {
        try {
            Warrior warrior = new Warrior(gunAttack, runMovement);
            String result = warrior.move();
            assert result.equals("runs swiftly") : "Move should return 'runs swiftly' for RunMovement";
            logTest("Move with Run Behavior", true);
        } catch (AssertionError e) {
            logTest("Move with Run Behavior", false, e.getMessage());
        }
    }
    
    private static void testMoveWithSneakBehavior(Warrior.AttackBehavior gunAttack, Warrior.MoveBehavior sneakMovement) {
        try {
            Warrior warrior = new Warrior(gunAttack, sneakMovement);
            String result = warrior.move();
            assert result.equals("Sneaks Quietly") : "Move should return 'Sneaks Quietly' for SneakMovement";
            logTest("Move with Sneak Behavior", true);
        } catch (AssertionError e) {
            logTest("Move with Sneak Behavior", false, e.getMessage());
        }
    }
    
    private static void testSetAttackBehavior(Warrior.AttackBehavior gunAttack, Warrior.AttackBehavior swordAttack, Warrior.MoveBehavior runMovement) {
        try {
            Warrior warrior = new Warrior(gunAttack, runMovement);
            
            // Initial attack
            assert warrior.attack().equals("Shoots a bullet") : "Initial attack should be gun attack";
            
            // Change to sword attack
            warrior.setAttackBehavior(swordAttack);
            assert warrior.attack().equals("slashes with sword") : "Attack should change to sword attack";
            
            logTest("Set Attack Behavior", true);
        } catch (AssertionError e) {
            logTest("Set Attack Behavior", false, e.getMessage());
        }
    }
    
    private static void testSetMoveBehavior(Warrior.AttackBehavior gunAttack, Warrior.MoveBehavior runMovement, Warrior.MoveBehavior sneakMovement) {
        try {
            Warrior warrior = new Warrior(gunAttack, runMovement);
            
            // Initial movement
            assert warrior.move().equals("runs swiftly") : "Initial movement should be run movement";
            
            // Change to sneak movement
            warrior.setMoveBehavior(sneakMovement);
            assert warrior.move().equals("Sneaks Quietly") : "Movement should change to sneak movement";
            
            logTest("Set Move Behavior", true);
        } catch (AssertionError e) {
            logTest("Set Move Behavior", false, e.getMessage());
        }
    }
    
    private static void testAllBehaviorCombinations(Warrior.AttackBehavior gunAttack, Warrior.AttackBehavior swordAttack, 
                                                   Warrior.MoveBehavior runMovement, Warrior.MoveBehavior sneakMovement) {
        try {
            // Test all four combinations of attack and movement behaviors
            
            // Combination 1: Gun + Run
            Warrior warrior1 = new Warrior(gunAttack, runMovement);
            assert warrior1.attack().equals("Shoots a bullet") : "Gun+Run: Attack should be gun";
            assert warrior1.move().equals("runs swiftly") : "Gun+Run: Movement should be run";
            
            // Combination 2: Gun + Sneak
            Warrior warrior2 = new Warrior(gunAttack, sneakMovement);
            assert warrior2.attack().equals("Shoots a bullet") : "Gun+Sneak: Attack should be gun";
            assert warrior2.move().equals("Sneaks Quietly") : "Gun+Sneak: Movement should be sneak";
            
            // Combination 3: Sword + Run
            Warrior warrior3 = new Warrior(swordAttack, runMovement);
            assert warrior3.attack().equals("slashes with sword") : "Sword+Run: Attack should be sword";
            assert warrior3.move().equals("runs swiftly") : "Sword+Run: Movement should be run";
            
            // Combination 4: Sword + Sneak
            Warrior warrior4 = new Warrior(swordAttack, sneakMovement);
            assert warrior4.attack().equals("slashes with sword") : "Sword+Sneak: Attack should be sword";
            assert warrior4.move().equals("Sneaks Quietly") : "Sword+Sneak: Movement should be sneak";
            
            logTest("All Behavior Combinations", true);
        } catch (AssertionError e) {
            logTest("All Behavior Combinations", false, e.getMessage());
        }
    }
    
    private static void testMultipleBehaviorChanges(Warrior.AttackBehavior gunAttack, Warrior.AttackBehavior swordAttack, 
                                                   Warrior.MoveBehavior runMovement, Warrior.MoveBehavior sneakMovement) {
        try {
            Warrior warrior = new Warrior(gunAttack, runMovement);
            
            // Change attack behavior multiple times
            warrior.setAttackBehavior(swordAttack);
            assert warrior.attack().equals("slashes with sword") : "Attack should be sword after first change";
            
            warrior.setAttackBehavior(gunAttack);
            assert warrior.attack().equals("Shoots a bullet") : "Attack should be gun after second change";
            
            // Change movement behavior multiple times
            warrior.setMoveBehavior(sneakMovement);
            assert warrior.move().equals("Sneaks Quietly") : "Movement should be sneak after first change";
            
            warrior.setMoveBehavior(runMovement);
            assert warrior.move().equals("runs swiftly") : "Movement should be run after second change";
            
            // Verify final state
            assert warrior.attack().equals("Shoots a bullet") : "Final attack should be gun";
            assert warrior.move().equals("runs swiftly") : "Final movement should be run";
            
            logTest("Multiple Behavior Changes", true);
        } catch (AssertionError e) {
            logTest("Multiple Behavior Changes", false, e.getMessage());
        }
    }
    
    private static void testStateIndependence(Warrior.AttackBehavior gunAttack, Warrior.AttackBehavior swordAttack, 
                                             Warrior.MoveBehavior runMovement, Warrior.MoveBehavior sneakMovement) {
        try {
            Warrior warrior1 = new Warrior(gunAttack, runMovement);
            Warrior warrior2 = new Warrior(swordAttack, sneakMovement);
            
            // Change warrior1's behavior
            warrior1.setAttackBehavior(swordAttack);
            warrior1.setMoveBehavior(sneakMovement);
            
            // Verify warrior2 is unaffected
            assert warrior2.attack().equals("slashes with sword") : "Warrior2 attack should remain sword";
            assert warrior2.move().equals("Sneaks Quietly") : "Warrior2 movement should remain sneak";
            
            // Verify warrior1 has the new behavior
            assert warrior1.attack().equals("slashes with sword") : "Warrior1 attack should be sword";
            assert warrior1.move().equals("Sneaks Quietly") : "Warrior1 movement should be sneak";
            
            logTest("State Independence", true);
        } catch (AssertionError e) {
            logTest("State Independence", false, e.getMessage());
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
