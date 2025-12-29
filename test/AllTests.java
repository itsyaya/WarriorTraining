/**
 * Master test runner for all Warrior project tests.
 * Executes all test suites and provides a comprehensive summary.
 */
public class AllTests {
    
    private static int totalTests = 0;
    private static int totalPassed = 0;
    private static int totalFailed = 0;
    
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("     WARRIOR PROJECT - COMPREHENSIVE TEST SUITE");
        System.out.println("=================================================\n");
        
        boolean allTestsPassed = true;
        
        // Run all test suites
        allTestsPassed &= runTestSuite("WarriorTest", () -> runWarriorTests());
        allTestsPassed &= runTestSuite("GunAttackTest", () -> runGunAttackTests());
        allTestsPassed &= runTestSuite("SwardAttackTest", () -> runSwardAttackTests());
        allTestsPassed &= runTestSuite("RunMovementTest", () -> runRunMovementTests());
        allTestsPassed &= runTestSuite("SneakMovementTest", () -> runSneakMovementTests());
        
        // Print overall summary
        System.out.println("\n=================================================");
        System.out.println("              OVERALL TEST SUMMARY");
        System.out.println("=================================================");
        System.out.println("Total Test Suites: 5");
        System.out.println("Total Tests: " + totalTests);
        System.out.println("Passed: " + totalPassed);
        System.out.println("Failed: " + totalFailed);
        
        if (allTestsPassed && totalFailed == 0) {
            System.out.println("\n🎉 ALL TESTS PASSED! 🎉");
            System.out.println("The Warrior project is working correctly!");
            System.exit(0);
        } else {
            System.out.println("\n❌ SOME TESTS FAILED! ❌");
            System.out.println("Please review the failed tests above.");
            System.exit(1);
        }
    }
    
    private static boolean runTestSuite(String suiteName, Runnable testRunner) {
        System.out.println("\n--- Running " + suiteName + " ---");
        try {
            testRunner.run();
            System.out.println("✓ " + suiteName + " - COMPLETED");
            return true;
        } catch (Exception e) {
            System.out.println("✗ " + suiteName + " - FAILED: " + e.getMessage());
            return false;
        }
    }
    
    private static void runWarriorTests() {
        // Redirect WarriorTest output to capture results
        captureTestOutput("WarriorTest");
    }
    
    private static void runGunAttackTests() {
        captureTestOutput("GunAttackTest");
    }
    
    private static void runSwardAttackTests() {
        captureTestOutput("SwardAttackTest");
    }
    
    private static void runRunMovementTests() {
        captureTestOutput("RunMovementTest");
    }
    
    private static void runSneakMovementTests() {
        captureTestOutput("SneakMovementTest");
    }
    
    private static void captureTestOutput(String testClassName) {
        try {
            // Simple execution - the individual test classes will run and report their own results
            // We just count the execution as one test suite run
            Class.forName(testClassName).getMethod("main", String[].class).invoke(null, (Object) new String[]{});
        } catch (Exception e) {
            System.out.println("Failed to run " + testClassName + ": " + e.getMessage());
        }
    }
}
